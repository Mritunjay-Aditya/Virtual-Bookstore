package com.example.VirtualBookstore.service;



import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.domain.Cart;
import com.example.VirtualBookstore.domain.CartItem;
import com.example.VirtualBookstore.domain.User;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.BookRepository;
import com.example.VirtualBookstore.repository.CartRepository;
import com.example.VirtualBookstore.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
private final CartRepository cartRepo;
private final UserRepository userRepo;
private final BookRepository bookRepo;

public CartService(CartRepository c, UserRepository u, BookRepository b) {
 this.cartRepo = c; this.userRepo = u; this.bookRepo = b;
}

@Transactional
public Cart getOrCreateCart(Long userId) {
 User u = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
 return cartRepo.findByUser(u).orElseGet(() -> cartRepo.save(Cart.builder().user(u).build()));
}

@Transactional
public Cart addItem(Long userId, Long bookId, int qty) {
 Cart cart = getOrCreateCart(userId);
 Book book = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));
 if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");

 CartItem existing = cart.getItems() == null ? null :
     cart.getItems().stream().filter(i -> i.getBook().getId().equals(bookId)).findFirst().orElse(null);

 if (existing == null) {
   cart.getItems().add(CartItem.builder().cart(cart).book(book).quantity(qty).build());
 } else {
   existing.setQuantity(existing.getQuantity() + qty);
 }
 return cartRepo.save(cart);
}

@Transactional
public Cart updateItem(Long userId, Long bookId, int qty) {
 Cart cart = getOrCreateCart(userId);
 CartItem item = cart.getItems().stream()
     .filter(i -> i.getBook().getId().equals(bookId)).findFirst()
     .orElseThrow(() -> new NotFoundException("Item not in cart"));
 if (qty <= 0) {
   cart.getItems().remove(item);
 } else {
   item.setQuantity(qty);
 }
 return cartRepo.save(cart);
}

public BigDecimal total(Cart cart) {
 return cart.getItems().stream()
     .map(i -> i.getBook().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
     .reduce(BigDecimal.ZERO, BigDecimal::add);
}
}
