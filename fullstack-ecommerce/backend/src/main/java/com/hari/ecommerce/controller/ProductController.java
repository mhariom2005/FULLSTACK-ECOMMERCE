package com.hari.ecommerce.controller;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api")
public class ProductController {
 private final ProductService service;public ProductController(ProductService s){service=s;}
 @GetMapping("/products") public Page<ProductResponse> search(@RequestParam(required=false) String q,@RequestParam(required=false) String category,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="12") int size,@RequestParam(defaultValue="newest") String sort){return service.search(q,category,page,size,sort);}
 @GetMapping("/products/{id}") public ProductResponse get(@PathVariable Long id){return service.get(id);}
 @PostMapping("/admin/products") public ProductResponse create(@Valid @RequestBody ProductRequest r){return service.create(r);}
 @PutMapping("/admin/products/{id}") public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){return service.update(id,r);}
 @DeleteMapping("/admin/products/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
