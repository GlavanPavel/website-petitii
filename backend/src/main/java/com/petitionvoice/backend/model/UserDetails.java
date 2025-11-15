package com.petitionvoice.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class UserDetails {
    @Id
    @Column(name = "user_details_id")
    private Integer id;

    @Column(unique=true)
    private String email;

    @Column(unique=true)
    private String telephone;

    private String password_hash;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_details_id")
    private User user;
}
