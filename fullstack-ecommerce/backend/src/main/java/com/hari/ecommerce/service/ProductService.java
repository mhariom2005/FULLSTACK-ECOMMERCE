package com.hari.ecommerce.service;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.model.Product;
import com.hari.ecommerce.repo.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class ProductService {
 private final ProductRepository repo;
 public ProductService(ProductRepository r){repo=r;}
 public Page<ProductResponse> search(String q,String category,int page,int size,String sort){if(page<0||size<1||size>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid pagination");String field=switch(sort==null?"newest":sort){case "price-asc"->"price";case "price-desc"->"price";case "name"->"name";default->"createdAt";};Sort.Direction dir="price-desc".equals(sort)?Sort.Direction.DESC:Sort.Direction.ASC;if(!"price-desc".equals(sort)&&!"price-asc".equals(sort)&&!"name".equals(sort))dir=Sort.Direction.DESC;return repo.search(blank(q),blank(category),PageRequest.of(page,size,Sort.by(dir,field))).map(this::map);}
 public ProductResponse get(Long id){Product p=repo.findById(id).filter(Product::isActive).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));return map(p);}
 @Transactional public ProductResponse create(ProductRequest r){return map(repo.save(new Product(r.name(),r.description(),r.price(),r.category(),r.stock(),r.imageUrl())));}
 @Transactional public ProductResponse update(Long id,ProductRequest r){Product p=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));p.update(r.name(),r.description(),r.price(),r.category(),r.stock(),r.imageUrl());return map(p);}
 @Transactional public void delete(Long id){Product p=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));p.deactivate();}
 public ProductResponse map(Product p){return new ProductResponse(p.getId(),p.getName(),p.getDescription(),p.getPrice(),p.getCategory(),p.getStock(),p.getImageUrl());}
 private String blank(String s){return s==null||s.isBlank()?null:s.trim();}
}
