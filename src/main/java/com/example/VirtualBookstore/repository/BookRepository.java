package com.example.VirtualBookstore.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.VirtualBookstore.domain.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
  Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
  Page<Book> findByAuthorContainingIgnoreCase(String author, Pageable pageable);

  @Query("""
    select b from Book b join b.categories c 
    where lower(c.name) = lower(:category)
  """)
  Page<Book> findByCategory(String category, Pageable pageable);
}
