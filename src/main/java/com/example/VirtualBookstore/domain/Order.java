package com.example.VirtualBookstore.domain;


//Order.java
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Entity @Table(name = "orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Order {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(optional = false) @JoinColumn(name = "user_id")
private User user;

@Column(nullable = false) private String status; // CREATED, PAID, SHIPPED, CANCELED
@Column(nullable = false) private BigDecimal total;
private String paymentId;
private Instant createdAt = Instant.now();

@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
private List<OrderItem> items;
}
