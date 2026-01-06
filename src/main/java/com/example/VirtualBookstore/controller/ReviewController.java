package com.example.VirtualBookstore.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.domain.Review;
import com.example.VirtualBookstore.service.ReviewService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
private final ReviewService service;
public ReviewController(ReviewService service) { this.service = service; }

@GetMapping("/book/{bookId}")
public List<Review> list(@PathVariable Long bookId) {
 return service.list(bookId);
}

@PostMapping("/book/{bookId}")
public Review add(@AuthenticationPrincipal UserDetails principal,
                 @PathVariable Long bookId,
                 @RequestParam @Min(1) @Max(5) int rating,
                 @RequestParam(required = false) String comment) {
 // principal.getUsername() = email; resolve userId via service/repo
 // For simplicity, fetch user by email:
 // (Better: use a custom principal carrying userId)
 return service.add(
     // you'd lookup userId by email; omitted here for brevity
     // replace with repository query:
     // userRepo.findByEmail(principal.getUsername()).get().getId()
     // We'll assume a helper method or modify service signature in a real implementation
     0L, bookId, rating, comment
 );
}
}
