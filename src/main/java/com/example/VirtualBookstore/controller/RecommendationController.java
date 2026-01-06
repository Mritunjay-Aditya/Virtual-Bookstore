package com.example.VirtualBookstore.controller;



import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.service.RecommendationService;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
private final RecommendationService service;
public RecommendationController(RecommendationService s) { this.service = s; }

@GetMapping("/copurchased/{bookId}")
public List<Long> coPurchased(@PathVariable Long bookId,
                             @RequestParam(defaultValue = "5") int limit) {
 return service.coPurchased(bookId, limit);
}
}
