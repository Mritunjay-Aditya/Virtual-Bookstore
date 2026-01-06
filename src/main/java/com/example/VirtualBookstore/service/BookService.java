package com.example.VirtualBookstore.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.exception.NotFoundException;
import com.example.VirtualBookstore.repository.BookRepository;

@Service
public class BookService {
private final BookRepository repo;
public BookService(BookRepository repo) { this.repo = repo; }

public Page<Book> search(String q, String author, String category, int page, int size) {
 Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
 if (category != null && !category.isBlank()) {
   return repo.findByCategory(category, pageable);
 }
 if (author != null && !author.isBlank()) {
   return repo.findByAuthorContainingIgnoreCase(author, pageable);
 }
 if (q != null && !q.isBlank()) {
   return repo.findByTitleContainingIgnoreCase(q, pageable);
 }
 return repo.findAll(pageable);
}

public Book get(Long id) {
 return repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
}

public Book save(Book b) { return repo.save(b); }
public void delete(Long id) { repo.deleteById(id); }
}
