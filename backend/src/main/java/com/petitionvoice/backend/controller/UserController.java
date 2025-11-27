package com.petitionvoice.backend.controller;

import com.petitionvoice.backend.dto.User.LoginRequest;
import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.dto.User.UserResponse;
import com.petitionvoice.backend.services.AuthenticationService;
import com.petitionvoice.backend.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/api/accounts")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(path="/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Integer id) {
        UserResponse user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // get all users
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @DeleteMapping(path="/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return new ResponseEntity<>("Account deleted successfully", HttpStatus.OK);
    }

    // i hope this function will be deleted in the future
    // delete all users
    @DeleteMapping(path="/all")
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return new ResponseEntity<>("All users have been deleted.", HttpStatus.OK);
    }
}
