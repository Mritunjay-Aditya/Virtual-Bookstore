package com.example.VirtualBookstore.domain;

//Book.java
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;

@Entity @Table(name = "books")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Book {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false) private String title;
@Column(nullable = false) private String author;
@Column(unique = true) private String isbn;
@Column(columnDefinition = "TEXT") private String description;
@Column(nullable = false) private BigDecimal price;
@Column(nullable = false) private Integer stock;
private String coverImageUrl;
private Double avgRating;
private Instant createdAt = Instant.now();

@ManyToMany
@JoinTable(name = "book_categories",
   joinColumns = @JoinColumn(name = "book_id"),
   inverseJoinColumns = @JoinColumn(name = "category_id"))
private Set<Category> categories;
}
