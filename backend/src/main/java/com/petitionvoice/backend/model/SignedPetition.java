package com.petitionvoice.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
@IdClass(SignedPetitionId.class)
public class SignedPetition {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "petition_id", referencedColumnName = "id")
    private AddedPetition addedPetition;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date_signed;

    public SignedPetition() {}

    public SignedPetition(User user, AddedPetition addedPetition, Date date_signed) {
        this.user = user;
        this.addedPetition = addedPetition;
        this.date_signed = date_signed;
    }
}
