package com.example.VirtualBookstore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VirtualBookstore.domain.Order;
import com.example.VirtualBookstore.domain.User;

public interface OrderRepository extends JpaRepository<Order, Long> {
  List<Order> findByUser(User user);
}
