package com.petitionvoice.backend.controller;

import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.model.User;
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
    public ResponseEntity<User> addUser(@RequestBody UserRegistrationRequest request) {
        User newUser = userService.registerUser(request);

        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @GetMapping(path="/all")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }
}
