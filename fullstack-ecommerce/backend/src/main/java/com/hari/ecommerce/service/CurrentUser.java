package com.hari.ecommerce.service;
import com.hari.ecommerce.model.AppUser;
import com.hari.ecommerce.repo.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
@Component
public class CurrentUser {
 private final UserRepository users;
 public CurrentUser(UserRepository users){this.users=users;}
 public AppUser get(){String email=SecurityContextHolder.getContext().getAuthentication().getName();return users.findByEmail(email).orElseThrow(()->new IllegalStateException("Authenticated user no longer exists"));}
}
