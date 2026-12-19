package com.hari.ecommerce.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private CustomerOrder order;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Product product;
 @Column(nullable=false,length=160) private String productName;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
 @Column(nullable=false) private Integer quantity;
 protected OrderItem(){}
 public OrderItem(Product p,int q){product=p;productName=p.getName();unitPrice=p.getPrice();quantity=q;}
 void setOrder(CustomerOrder o){order=o;}
 public String getProductName(){return productName;} public BigDecimal getUnitPrice(){return unitPrice;} public Integer getQuantity(){return quantity;}
}
