package com.petitionvoice.backend.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "authorization")
public class UserController {
    @GetMapping("/details")
    public ResponseEntity<String> getUserDetails() {
        // TODO: Implement logic to get current user details
        return ResponseEntity.ok("Endpoint skeleton for: Get User Details");
    }

    @GetMapping("/{id}/signed-petitions")
    public ResponseEntity<String> getSignedPetitions(@PathVariable Integer id) {
        // TODO: Return list of signed petitions
        return ResponseEntity.ok("Endpoint skeleton for: Signed Petitions for user " + id);
    }

    @GetMapping("/{id}/submitted-petitions")
    public ResponseEntity<String> getSubmittedPetitions(@PathVariable Integer id) {
        // TODO: Return list of submitted petitions
        return ResponseEntity.ok("Endpoint skeleton for: Submitted Petitions for user " + id);
    }

    @GetMapping("/{id}/statistics")
    public ResponseEntity<String> getUserStatistics(@PathVariable Integer id) {
        // TODO: Return user statistics object
        return ResponseEntity.ok("Endpoint skeleton for: User Statistics for user " + id);
    }

    @PostMapping("/generate-confirmation-code")
    public ResponseEntity<String> generateConfirmationCode(@RequestBody Map<String, Object> payload) {
        // TODO: Generate code and send email. Payload should contain email.
        return ResponseEntity.ok("Endpoint skeleton for: Generate Confirmation Code");
    }

    @PostMapping("/verify-confirmation-code")
    public ResponseEntity<String> verifyConfirmationCode(@RequestBody Map<String, Object> payload) {
        // TODO: Verify code. Payload should contain email and code.
        return ResponseEntity.ok("Endpoint skeleton for: Verify Confirmation Code");
    }
}
