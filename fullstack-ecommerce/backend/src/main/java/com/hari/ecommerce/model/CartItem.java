package com.hari.ecommerce.model;
import jakarta.persistence.*;
@Entity @Table(name="cart_items",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","product_id"}))
public class CartItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private AppUser user;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Product product;
 @Column(nullable=false) private Integer quantity;
 protected CartItem(){}
 public CartItem(AppUser u,Product p,int q){user=u;product=p;quantity=q;}
 public Long getId(){return id;} public AppUser getUser(){return user;} public Product getProduct(){return product;}
 public Integer getQuantity(){return quantity;} public void setQuantity(int q){quantity=q;}
}
