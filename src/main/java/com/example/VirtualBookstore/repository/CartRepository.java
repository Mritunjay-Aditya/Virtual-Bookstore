package com.example.VirtualBookstore.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VirtualBookstore.domain.Cart;
import com.example.VirtualBookstore.domain.User;

public interface CartRepository extends JpaRepository<Cart, Long> {
  Optional<Cart> findByUser(User user);
}
