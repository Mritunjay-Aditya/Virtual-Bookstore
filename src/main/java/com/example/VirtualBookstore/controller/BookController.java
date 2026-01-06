package com.example.VirtualBookstore.controller;


import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
private final BookService service;
public BookController(BookService service) { this.service = service; }

@GetMapping
public Page<Book> list(
   @RequestParam(required = false) String q,
   @RequestParam(required = false) String author,
   @RequestParam(required = false) String category,
   @RequestParam(defaultValue = "0") int page,
   @RequestParam(defaultValue = "10") int size) {
 return service.search(q, author, category, page, size);
}

@GetMapping("/{id}")
public Book get(@PathVariable Long id) { return service.get(id); }

@PreAuthorize("hasRole('ADMIN')")
@PostMapping
public ResponseEntity<Book> create(@RequestBody Book b) {
 return ResponseEntity.status(HttpStatus.CREATED).body(service.save(b));
}

@PreAuthorize("hasRole('ADMIN')")
@PutMapping("/{id}")
public Book update(@PathVariable Long id, @RequestBody Book b) {
 b.setId(id);
 return service.save(b);
}

@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
 service.delete(id);
 return ResponseEntity.noContent().build();
}
}
