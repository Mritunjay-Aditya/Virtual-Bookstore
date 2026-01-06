package com.example.VirtualBookstore.domain;

//Cart.java
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.List;

@Entity @Table(name = "carts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Cart {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@OneToOne(optional = false) @JoinColumn(name = "user_id", unique = true)
private User user;

private Instant updatedAt = Instant.now();

@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
private List<CartItem> items;
}
