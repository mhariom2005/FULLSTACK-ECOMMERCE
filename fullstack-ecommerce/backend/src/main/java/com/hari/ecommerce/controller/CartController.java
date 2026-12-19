package com.hari.ecommerce.controller;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.service.CartService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/cart")
public class CartController {
 private final CartService service;public CartController(CartService s){service=s;}
 @GetMapping public CartResponse get(){return service.get();}
 @PostMapping("/items") public CartResponse add(@Valid @RequestBody CartRequest r){return service.add(r);}
 @PutMapping("/items/{productId}") public CartResponse update(@PathVariable Long productId,@Valid @RequestBody QuantityRequest r){return service.update(productId,r.quantity());}
 @DeleteMapping("/items/{productId}") public void remove(@PathVariable Long productId){service.remove(productId);}
}
