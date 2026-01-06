package com.example.VirtualBookstore.domain;


//CartItem.java
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "cart_items",
     uniqueConstraints = @UniqueConstraint(columnNames = {"cart_id","book_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartItem {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(optional = false) @JoinColumn(name = "cart_id")
private Cart cart;

@ManyToOne(optional = false) @JoinColumn(name = "book_id")
private Book book;

@Column(nullable = false) private Integer quantity;
}
