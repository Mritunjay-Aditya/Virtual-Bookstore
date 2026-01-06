package com.example.VirtualBookstore.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.domain.Review;
import com.example.VirtualBookstore.domain.User;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.BookRepository;
import com.example.VirtualBookstore.repository.ReviewRepository;
import com.example.VirtualBookstore.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ReviewService {
private final ReviewRepository reviewRepo;
private final BookRepository bookRepo;
private final UserRepository userRepo;

public ReviewService(ReviewRepository r, BookRepository b, UserRepository u) {
 this.reviewRepo = r; this.bookRepo = b; this.userRepo = u;
}

public List<Review> list(Long bookId) {
 Book b = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));
 return reviewRepo.findByBook(b);
}

@Transactional
public Review add(Long userId, Long bookId, int rating, String comment) {
 if (reviewRepo.existsByUserIdAndBookId(userId, bookId)) {
   throw new IllegalArgumentException("You already reviewed this book");
 }
 User u = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
 Book b = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));
 Review r = Review.builder().user(u).book(b).rating(rating).comment(comment).build();
 Review saved = reviewRepo.save(r);
 // update average rating
 List<Review> reviews = reviewRepo.findByBook(b);
 double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
 b.setAvgRating(avg);
 bookRepo.save(b);
 return saved;
}
}
