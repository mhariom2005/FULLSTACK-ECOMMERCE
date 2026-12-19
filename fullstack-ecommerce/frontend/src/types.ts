export type Product = {id:number;name:string;description:string;price:number;category:string;stock:number;imageUrl?:string}
export type Auth = {token:string;email:string;fullName:string;role:string}
export type Cart = {items:{productId:number;name:string;price:number;quantity:number;lineTotal:number}[];total:number}
export type Order = {id:number;total:number;shippingAddress:string;status:string;createdAt:string;items:{productName:string;unitPrice:number;quantity:number}[]}
