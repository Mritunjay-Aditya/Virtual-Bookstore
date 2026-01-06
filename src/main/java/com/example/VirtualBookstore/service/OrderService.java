package com.example.VirtualBookstore.service;



import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Cart;
import com.example.VirtualBookstore.domain.Order;
import com.example.VirtualBookstore.domain.OrderItem;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.OrderRepository;
import com.example.VirtualBookstore.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {
private final OrderRepository orderRepo;
private final CartService cartService;
private final UserRepository userRepo;

public OrderService(OrderRepository o, CartService c, UserRepository u) {
 this.orderRepo = o; this.cartService = c; this.userRepo = u;
}

@Transactional
public Order checkout(Long userId, String paymentId) {
 Cart cart = cartService.getOrCreateCart(userId);
 if (cart.getItems() == null || cart.getItems().isEmpty()) {
   throw new IllegalArgumentException("Cart is empty");
 }
 BigDecimal total = cartService.total(cart);

 Order order = Order.builder()
     .user(userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found")))
     .status("PAID")
     .paymentId(paymentId)
     .total(total)
     .build();

 // move items
 List<OrderItem> items = cart.getItems().stream()
     .map(ci -> OrderItem.builder()
         .order(order)
         .book(ci.getBook())
         .price(ci.getBook().getPrice())
         .quantity(ci.getQuantity())
         .build())
     .toList();
 order.setItems(items);

 // clear cart
 cart.getItems().clear();

 return orderRepo.save(order);
}
}
