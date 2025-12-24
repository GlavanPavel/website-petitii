package com.petitionvoice.backend.dto.Petition;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PetitionFeedbackRequest {

    @NotBlank(message = "State is required (APPROVED, REJECTED)")
    private String state;

    @NotBlank(message = "Feedback is required")
    @Size(min = 5, message = "Feedback must be explicit (at least 5 characters)")
    private String feedback;
}