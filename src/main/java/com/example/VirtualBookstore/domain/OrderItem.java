package com.example.VirtualBookstore.domain;


//OrderItem.java
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity @Table(name = "order_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(optional = false) @JoinColumn(name = "order_id")
private Order order;

@ManyToOne(optional = false) @JoinColumn(name = "book_id")
private Book book;

@Column(nullable = false) private BigDecimal price;
@Column(nullable = false) private Integer quantity;
}
