package com.basic.crud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "username", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @NotNull
    private LocalDate purchaseDate;

    @NotBlank
    private String deliveryTime;

    @NotBlank
    private String location;

    @Min(1)
    private int quantity;

    @Size(max = 500)
    private String message;

    // getters/setters
}
