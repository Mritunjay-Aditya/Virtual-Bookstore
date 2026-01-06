package com.example.VirtualBookstore.domain;

//Review.java
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity @Table(name = "reviews",
     uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","book_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Review {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(optional = false) @JoinColumn(name = "user_id")
private User user;

@ManyToOne(optional = false) @JoinColumn(name = "book_id")
private Book book;

@Column(nullable = false) private Integer rating;
@Column(columnDefinition = "TEXT") private String comment;
private Instant createdAt = Instant.now();
}
