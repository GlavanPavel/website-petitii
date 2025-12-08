package com.petitionvoice.backend.controller;

import com.petitionvoice.backend.dto.User.LoginRequest;
import com.petitionvoice.backend.dto.User.UserDetailsResponse;
import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.dto.User.UserResponse;
import com.petitionvoice.backend.model.User;
import com.petitionvoice.backend.services.AuthenticationService;
import com.petitionvoice.backend.services.JwtService;
import com.petitionvoice.backend.security.SecurityUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/accounts")
@RestController
public class AuthenticationController {

    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRegistrationRequest registerUserDto) {
        User registeredUser = authenticationService.register(registerUserDto);

        UserResponse response = convertToUserResponse(registeredUser);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> authenticate(@RequestBody LoginRequest loginUserDto) {
        User authenticatedUser = authenticationService.login(loginUserDto);

        SecurityUser securityUser = new SecurityUser(authenticatedUser);

        String jwtToken = jwtService.generateToken(securityUser);

        return ResponseEntity.ok(jwtToken);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return new ResponseEntity<>("Logged out successfully", HttpStatus.OK);
    }

    private UserResponse convertToUserResponse(User user) {
        UserDetailsResponse userDetailsDTO = new UserDetailsResponse();
        if (user.getUserDetails() != null) {
            userDetailsDTO.setId(user.getUserDetails().getId());
            userDetailsDTO.setEmail(user.getUserDetails().getEmail());
            userDetailsDTO.setTelephone(user.getUserDetails().getTelephone());
        }

        UserResponse userDTO = new UserResponse();
        userDTO.setId(user.getId());
        userDTO.setFirstName(user.getFirst_name());
        userDTO.setLastName(user.getLast_name());
        userDTO.setRole(user.getRole());
        userDTO.setUserDetails(userDetailsDTO);

        return userDTO;
    }
}