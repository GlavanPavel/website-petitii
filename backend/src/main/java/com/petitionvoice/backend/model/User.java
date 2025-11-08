package com.petitionvoice.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer id;

    @Column(unique=true)
    private String email;

    @Column(nullable=true)
    private String password_hash;

    private String telephone;

    private String first_name;

    private String last_name;

    private Integer role;
}
