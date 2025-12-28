package com.petitionvoice.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class SignedPetition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_petition", referencedColumnName = "id")
    private AddedPetition addedPetition;

    private String email;
    private String telephone;
    private String first_name;
    private String last_name;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date_signed;
}
