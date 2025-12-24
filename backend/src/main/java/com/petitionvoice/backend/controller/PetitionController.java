package com.petitionvoice.backend.controller;

import com.petitionvoice.backend.dto.Petition.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RequestMapping("/api/petitions")
@RestController
@SecurityRequirement(name = "authorization")
public class PetitionController {

    @GetMapping
    public ResponseEntity<List<PetitionResponse>> getAllPetitions(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category
    ) {
        return ResponseEntity.ok(Collections.emptyList());
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<PetitionResponse> getPetitionDetails(@PathVariable Integer id) {
        return ResponseEntity.ok(new PetitionResponse());
    }

    @GetMapping("/{id}/signatures")
    public ResponseEntity<List<String>> getPetitionSignatures(@PathVariable Integer id) {
        return ResponseEntity.ok(Collections.emptyList());
    }

    @GetMapping("/{id}/statistics")
    public ResponseEntity<String> getPetitionStatistics(@PathVariable Integer id) {
        return ResponseEntity.ok("Statistics placeholder");
    }

    @PostMapping
    public ResponseEntity<PetitionResponse> createPetition(
            @Valid @RequestBody PetitionCreateRequest payload
    ) {
        return ResponseEntity.ok(new PetitionResponse());
    }

    @PostMapping("/{id}/signatures")
    public ResponseEntity<String> signPetition(
            @PathVariable Integer id,
            @Valid @RequestBody GuestSignatureRequest payload
    ) {
        return ResponseEntity.ok("Signature added");
    }

    @PostMapping("/{id}/feedback")
    public ResponseEntity<String> giveFeedback(
            @PathVariable Integer id,
            @Valid @RequestBody PetitionFeedbackRequest payload
    ) {
        return ResponseEntity.ok("Feedback submitted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetitionResponse> updatePetition(
            @PathVariable Integer id,
            @Valid @RequestBody PetitionUpdateRequest payload
    ) {
        return ResponseEntity.ok(new PetitionResponse());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePetition(@PathVariable Integer id) {
        return ResponseEntity.ok("Petition deleted");
    }
}