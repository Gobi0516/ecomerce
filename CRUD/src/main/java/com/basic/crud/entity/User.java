package com.basic.crud.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    private String username; // unique (from Auth0 token)

    @NotBlank
    private String name;

    @Email
    private String email;

    private String contactNumber;
    private String country;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;

    // getters/setters
}
