package com.petitionvoice.backend.dto.Petition;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class PetitionResponse {
    private Integer id;
    private String title;
    private String category;
    private String description;
    private String state;
    private Integer goal;
    private Integer currentSignatures;
    private Date creationDate;
    private Date expirationDate;
    private String creatorName;
    private String feedback;
}