package com.example.VirtualBookstore.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.domain.Book;
import com.example.VirtualBookstore.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/admin/books")
public class AdminBookController {
  private final BookService bookService;
  public AdminBookController(BookService bookService) { this.bookService = bookService; }

  @Operation(summary = "Create book (Admin)", security = @SecurityRequirement(name = "bearerAuth"))
  @PreAuthorize("hasRole('ADMIN')")
  @PostMapping
  public ResponseEntity<Book> create(@RequestBody Book b) {
    return ResponseEntity.status(HttpStatus.CREATED).body(bookService.save(b));
  }

  @Operation(summary = "Update book (Admin)", security = @SecurityRequirement(name = "bearerAuth"))
  @PreAuthorize("hasRole('ADMIN')")
  @PutMapping("/{id}")
  public Book update(@PathVariable Long id, @RequestBody Book b) {
    b.setId(id);
    return bookService.save(b);
  }

  @Operation(summary = "Delete book (Admin)", security = @SecurityRequirement(name = "bearerAuth"))
  @PreAuthorize("hasRole('ADMIN')")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    bookService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
