package com.example.VirtualBookstore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.domain.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
  List<Review> findByBook(Book book);
  boolean existsByUserIdAndBookId(Long userId, Long bookId);
}
