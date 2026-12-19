package com.hari.ecommerce.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="products", indexes={@Index(name="idx_products_name",columnList="name"),@Index(name="idx_products_category",columnList="category")})
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=160) private String name;
 @Column(nullable=false,length=4000) private String description;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @Column(nullable=false,length=80) private String category;
 @Column(nullable=false) private Integer stock;
 @Column(length=1000) private String imageUrl;
 @Column(nullable=false) private boolean active=true;
 @Version private Long version;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 protected Product(){}
 public Product(String n,String d,BigDecimal p,String c,int s,String image){name=n;description=d;price=p;category=c;stock=s;imageUrl=image;}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public BigDecimal getPrice(){return price;} public String getCategory(){return category;} public Integer getStock(){return stock;}
 public String getImageUrl(){return imageUrl;} public boolean isActive(){return active;}
 public void update(String n,String d,BigDecimal p,String c,int s,String image){name=n;description=d;price=p;category=c;stock=s;imageUrl=image;}
 public void deactivate(){active=false;}
}
