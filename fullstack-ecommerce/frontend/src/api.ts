import type {Auth,Cart,Order,Product} from './types'
const BASE = `${(import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080').replace(/\/$/, '')}/api`;
let token=localStorage.getItem('token')||''
export function setToken(value:string){token=value;if(value)localStorage.setItem('token',value);else localStorage.removeItem('token')}
async function request<T>(path:string,init:RequestInit={}):Promise<T>{
 const headers=new Headers(init.headers);headers.set('Content-Type','application/json');if(token)headers.set('Authorization',`Bearer ${token}`)
 const response=await fetch(BASE+path,{...init,headers});if(!response.ok){let message=`Request failed (${response.status})`;try{const body=await response.json();message=body.detail||body.message||body.error||message}catch{}throw new Error(message)}
 if(response.status===204)return undefined as T;return response.json()
}
export const api={
 register:(fullName:string,email:string,password:string)=>request<Auth>('/auth/register',{method:'POST',body:JSON.stringify({fullName,email,password})}),
 login:(email:string,password:string)=>request<Auth>('/auth/login',{method:'POST',body:JSON.stringify({email,password})}),
 products:(q:string,category:string,page=0,sort='newest')=>request<{content:Product[];totalPages:number;totalElements:number}>(`/products?q=${encodeURIComponent(q)}&category=${encodeURIComponent(category)}&page=${page}&size=12&sort=${sort}`),
 addCart:(productId:number,quantity:number)=>request<Cart>('/cart/items',{method:'POST',body:JSON.stringify({productId,quantity})}),
 cart:()=>request<Cart>('/cart'),
 updateCart:(id:number,quantity:number)=>request<Cart>(`/cart/items/${id}`,{method:'PUT',body:JSON.stringify({quantity})}),
 removeCart:(id:number)=>request<void>(`/cart/items/${id}`,{method:'DELETE'}),
 checkout:(shippingAddress:string)=>request<Order>('/orders/checkout',{method:'POST',body:JSON.stringify({shippingAddress,paymentMethod:'DEMO'})}),
 orders:()=>request<Order[]>('/orders/my'),
 adminCreate:(p:Omit<Product,'id'>)=>request<Product>('/admin/products',{method:'POST',body:JSON.stringify(p)})
}
