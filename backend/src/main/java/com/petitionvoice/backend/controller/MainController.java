package com.petitionvoice.backend.controller;

import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.dto.User.UserResponse;
import com.petitionvoice.backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/demo")
public class MainController {

    private final UserService userService;

    public MainController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(path="/add")
    public ResponseEntity<UserResponse> addUser(@RequestBody UserRegistrationRequest request) {
        UserResponse newUser = userService.registerUser(request);

        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @GetMapping(path="/all")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @DeleteMapping(path="/all")
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return new ResponseEntity<>("All users have been deleted.", HttpStatus.OK);
    }
}
