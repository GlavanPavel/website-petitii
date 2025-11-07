package com.petitionvoice.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class AddedPetition {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_user_id", referencedColumnName = "id")
    private User creator;

    private String category;
    private String description;
    private Date expiration_date;
    private Date creation_date;
    private Integer goal;
    private String state;
    private Integer count = 0;
    private String feedback;
}
