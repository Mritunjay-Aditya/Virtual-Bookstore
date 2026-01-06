package com.example.VirtualBookstore.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.domain.Cart;
import com.example.VirtualBookstore.domain.User;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.UserRepository;
import com.example.VirtualBookstore.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

  private final CartService cartService;
  private final UserRepository userRepo;

  public CartController(CartService cartService, UserRepository userRepo) {
    this.cartService = cartService;
    this.userRepo = userRepo;
  }

  private Long currentUserId(UserDetails principal) {
    if (principal == null) throw new NotFoundException("Not authenticated");
    User u = userRepo.findByEmail(principal.getUsername())
        .orElseThrow(() -> new NotFoundException("User not found"));
    return u.getId();
  }

  /**
   * Get current user's cart (creates one if missing)
   */
  @GetMapping
  public Cart getMyCart(@AuthenticationPrincipal UserDetails principal) {
    Long userId = currentUserId(principal);
    return cartService.getOrCreateCart(userId);
  }

  /**
   * Add item to cart
   * Example: POST /api/cart/items?bookId=1&qty=2
   */
  @PostMapping("/items")
  public Cart addItem(@AuthenticationPrincipal UserDetails principal,
                      @RequestParam Long bookId,
                      @RequestParam int qty) {
    Long userId = currentUserId(principal);
    return cartService.addItem(userId, bookId, qty);
  }

  /**
   * Update item quantity
   * Example: PUT /api/cart/items?bookId=1&qty=3
   * If qty <= 0, item will be removed.
   */
  @PutMapping("/items")
  public Cart updateItem(@AuthenticationPrincipal UserDetails principal,
                         @RequestParam Long bookId,
                         @RequestParam int qty) {
    Long userId = currentUserId(principal);
    return cartService.updateItem(userId, bookId, qty);
  }

  /**
   * Remove item from cart
   */
  @DeleteMapping("/items/{bookId}")
  public ResponseEntity<Void> removeItem(@AuthenticationPrincipal UserDetails principal,
                                         @PathVariable Long bookId) {
    Long userId = currentUserId(principal);
    cartService.updateItem(userId, bookId, 0);
    return ResponseEntity.noContent().build();
  }
}
