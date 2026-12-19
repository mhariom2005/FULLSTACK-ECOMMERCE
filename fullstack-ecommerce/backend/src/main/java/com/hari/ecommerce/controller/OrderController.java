package com.hari.ecommerce.controller;
import com.hari.ecommerce.dto.ApiDtos.*;
import com.hari.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api")
public class OrderController {
 private final OrderService service;public OrderController(OrderService s){service=s;}
 @PostMapping("/orders/checkout") public OrderResponse checkout(@Valid @RequestBody CheckoutRequest r){return service.checkout(r);}
 @GetMapping("/orders/my") public List<OrderResponse> mine(){return service.mine();}
 @GetMapping("/orders/{id}") public OrderResponse get(@PathVariable Long id){return service.get(id);}
 @PatchMapping("/admin/orders/{id}/status") public OrderResponse status(@PathVariable Long id,@Valid @RequestBody StatusRequest r){return service.updateStatus(id,r.status());}
}
