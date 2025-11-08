package com.petitionvoice.backend.model;

import lombok.EqualsAndHashCode;

import java.io.Serializable;

@EqualsAndHashCode
public class SignedPetitionId implements Serializable {
    private Integer user;
    private Integer addedPetition;
}