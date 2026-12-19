package com.hari.ecommerce.service;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.model.*;
import com.hari.ecommerce.repo.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;
@Service
public class OrderService {
 private final CartItemRepository carts;private final ProductRepository products;private final OrderRepository orders;private final CurrentUser current;
 public OrderService(CartItemRepository c,ProductRepository p,OrderRepository o,CurrentUser u){carts=c;products=p;orders=o;current=u;}
 @Transactional
 public OrderResponse checkout(CheckoutRequest request){
  if(!"DEMO".equalsIgnoreCase(request.paymentMethod()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Only DEMO payment is supported in this application");
  AppUser user=current.get();List<CartItem> items=carts.findByUserId(user.getId());if(items.isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cart is empty");
  BigDecimal total=BigDecimal.ZERO;
  for(CartItem item:items){Product p=products.findById(item.getProduct().getId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));int changed=products.decrementStock(p.getId(),item.getQuantity());if(changed!=1)throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock for "+p.getName());total=total.add(p.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));}
  CustomerOrder order=new CustomerOrder(user,total,request.shippingAddress().trim());
  for(CartItem item:items){Product p=products.findById(item.getProduct().getId()).orElseThrow();order.addItem(new OrderItem(p,item.getQuantity()));}
  CustomerOrder saved=orders.save(order);carts.deleteByUserId(user.getId());return map(saved);
 }
 @Transactional(readOnly=true) public List<OrderResponse> mine(){return orders.findByUserIdOrderByCreatedAtDesc(current.get().getId()).stream().map(this::map).toList();}
 @Transactional(readOnly=true) public OrderResponse get(Long id){CustomerOrder o=orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));if(!o.getUser().getId().equals(current.get().getId()))throw new ResponseStatusException(HttpStatus.FORBIDDEN,"You cannot view this order");return map(o);}
 @Transactional public OrderResponse updateStatus(Long id,OrderStatus status){CustomerOrder o=orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));if(o.getStatus()==OrderStatus.CANCELLED||o.getStatus()==OrderStatus.DELIVERED)throw new ResponseStatusException(HttpStatus.CONFLICT,"This order can no longer be changed");o.setStatus(status);return map(o);}
 private OrderResponse map(CustomerOrder o){return new OrderResponse(o.getId(),o.getTotal(),o.getShippingAddress(),o.getStatus(),o.getCreatedAt().toString(),o.getItems().stream().map(i->new OrderLine(i.getProductName(),i.getUnitPrice(),i.getQuantity())).toList());}
}
