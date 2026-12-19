package com.hari.ecommerce.service;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.model.*;
import com.hari.ecommerce.repo.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.*;
import java.util.*;
@Service
public class CartService {
 private final CartItemRepository carts;private final ProductRepository products;private final CurrentUser current;
 public CartService(CartItemRepository c,ProductRepository p,CurrentUser u){carts=c;products=p;current=u;}
 @Transactional public CartResponse add(CartRequest r){AppUser u=current.get();Product p=products.findById(r.productId()).filter(Product::isActive).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));if(p.getStock()<r.quantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Requested quantity is not available");CartItem item=carts.findByUserIdAndProductId(u.getId(),p.getId()).orElse(null);if(item==null)carts.save(new CartItem(u,p,r.quantity()));else{int next=item.getQuantity()+r.quantity();if(next>99||next>p.getStock())throw new ResponseStatusException(HttpStatus.CONFLICT,"Requested quantity is not available");item.setQuantity(next);}return get();}
 @Transactional public CartResponse update(Long productId,int quantity){AppUser u=current.get();CartItem item=carts.findByUserIdAndProductId(u.getId(),productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Cart item not found"));if(quantity>item.getProduct().getStock())throw new ResponseStatusException(HttpStatus.CONFLICT,"Requested quantity is not available");item.setQuantity(quantity);return get();}
 @Transactional public void remove(Long id){carts.deleteByUserIdAndProductId(current.get().getId(),id);}
 @Transactional(readOnly=true) public CartResponse get(){List<CartLine> lines=carts.findByUserId(current.get().getId()).stream().map(i->new CartLine(i.getProduct().getId(),i.getProduct().getName(),i.getProduct().getPrice(),i.getQuantity(),i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))).toList();BigDecimal total=lines.stream().map(CartLine::lineTotal).reduce(BigDecimal.ZERO,BigDecimal::add);return new CartResponse(lines,total);}
}
