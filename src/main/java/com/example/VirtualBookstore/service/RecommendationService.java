package com.example.VirtualBookstore.service;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Order;
import com.example.VirtualBookstore.domain.OrderItem;
import com.example.VirtualBookstore.repository.OrderRepository;

@Service
public class RecommendationService {

private final OrderRepository orderRepo;

public RecommendationService(OrderRepository orderRepo) {
 this.orderRepo = orderRepo;
}

// Given a bookId, return top co-purchased books
public List<Long> coPurchased(Long bookId, int limit) {
 // naive in-memory approach based on order items
 Map<Long, Integer> freq = new HashMap<>();
 for (Order o : orderRepo.findAll()) {
   boolean contains = o.getItems().stream().anyMatch(oi -> oi.getBook().getId().equals(bookId));
   if (!contains) continue;
   for (OrderItem oi : o.getItems()) {
     Long otherId = oi.getBook().getId();
     if (otherId.equals(bookId)) continue;
     freq.merge(otherId, 1, Integer::sum);
   }
 }
 return freq.entrySet().stream()
     .sorted((a,b) -> Integer.compare(b.getValue(), a.getValue()))
     .limit(limit)
     .map(Map.Entry::getKey)
     .collect(Collectors.toList());
}
}
