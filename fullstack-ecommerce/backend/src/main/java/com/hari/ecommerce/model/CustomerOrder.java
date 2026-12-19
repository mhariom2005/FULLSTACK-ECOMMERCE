package com.hari.ecommerce.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="customer_orders", indexes=@Index(name="idx_order_user_created",columnList="user_id,created_at"))
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private AppUser user;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total;
 @Column(nullable=false,length=500) private String shippingAddress;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private OrderStatus status=OrderStatus.PLACED;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 protected CustomerOrder(){}
 public CustomerOrder(AppUser user,BigDecimal total,String address){this.user=user;this.total=total;shippingAddress=address;}
 public void addItem(OrderItem item){items.add(item);item.setOrder(this);}
 public Long getId(){return id;} public AppUser getUser(){return user;} public BigDecimal getTotal(){return total;}
 public String getShippingAddress(){return shippingAddress;} public OrderStatus getStatus(){return status;}
 public Instant getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;}
 public void setStatus(OrderStatus s){status=s;}
}
