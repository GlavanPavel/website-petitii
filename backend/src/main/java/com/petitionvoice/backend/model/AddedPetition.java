package com.petitionvoice.backend.model;

import com.petitionvoice.backend.enums.PetitionState;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class AddedPetition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_user_id", referencedColumnName = "id")
    private User creator;

    // title nu e in ADD dar whatever, presupun ca va fi de folos
    private String title;

    private String category;
    private String description;
    private Date expiration_date;
    private Date creation_date;
    private Integer goal;
    private PetitionState state;
    private Integer count = 0;
    private String feedback;
}
