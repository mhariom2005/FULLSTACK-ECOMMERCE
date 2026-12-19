package com.hari.ecommerce.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
import com.hari.ecommerce.model.OrderStatus;
public final class ApiDtos {
 private ApiDtos(){}
 public record RegisterRequest(@NotBlank @Size(max=100) String fullName,@Email @NotBlank String email,@Size(min=8,max=72) String password){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 public record AuthResponse(String token,String email,String fullName,String role){}
 public record ProductRequest(@NotBlank @Size(max=160) String name,@NotBlank @Size(max=4000) String description,@NotNull @DecimalMin("0.01") BigDecimal price,@NotBlank String category,@NotNull @Min(0) Integer stock,String imageUrl){}
 public record CartRequest(@NotNull Long productId,@Min(1) @Max(99) int quantity){}
 public record QuantityRequest(@Min(1) @Max(99) int quantity){}
 public record CheckoutRequest(@NotBlank @Size(max=500) String shippingAddress,@NotBlank String paymentMethod){}
 public record StatusRequest(@NotNull OrderStatus status){}
 public record ProductResponse(Long id,String name,String description,BigDecimal price,String category,Integer stock,String imageUrl){}
 public record CartLine(Long productId,String name,BigDecimal price,int quantity,BigDecimal lineTotal){}
 public record CartResponse(List<CartLine> items,BigDecimal total){}
 public record OrderLine(String productName,BigDecimal unitPrice,int quantity){}
 public record OrderResponse(Long id,BigDecimal total,String shippingAddress,OrderStatus status,String createdAt,List<OrderLine> items){}
}
