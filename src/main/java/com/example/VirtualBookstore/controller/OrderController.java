package com.example.VirtualBookstore.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.domain.Order;
import com.example.VirtualBookstore.domain.User;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.OrderRepository;
import com.example.VirtualBookstore.repository.UserRepository;
import com.example.VirtualBookstore.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

  private final OrderService orderService;
  private final OrderRepository orderRepo;
  private final UserRepository userRepo;

  public OrderController(OrderService orderService, OrderRepository orderRepo, UserRepository userRepo) {
    this.orderService = orderService;
    this.orderRepo = orderRepo;
    this.userRepo = userRepo;
  }

  private Long currentUserId(UserDetails principal) {
    if (principal == null) throw new NotFoundException("Not authenticated");
    User u = userRepo.findByEmail(principal.getUsername())
        .orElseThrow(() -> new NotFoundException("User not found"));
    return u.getId();
  }

  /**
   * List orders for the current user
   */
  @GetMapping
  public List<Order> myOrders(@AuthenticationPrincipal UserDetails principal) {
    Long userId = currentUserId(principal);
    User u = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
    return orderRepo.findByUser(u);
  }

  /**
   * Checkout current user's cart; requires paymentId returned by your PaymentService
   * Example: POST /api/orders/checkout?paymentId=PAY-123
   */
  @PostMapping("/checkout")
  public Order checkout(@AuthenticationPrincipal UserDetails principal,
                        @RequestParam String paymentId) {
    Long userId = currentUserId(principal);
    return orderService.checkout(userId, paymentId);
  }
}
