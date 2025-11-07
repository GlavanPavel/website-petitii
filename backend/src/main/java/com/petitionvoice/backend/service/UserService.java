package com.petitionvoice.backend.service;

import org.springframework.stereotype.Service;
import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.model.User;
import com.petitionvoice.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserRegistrationRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirst_name(request.getFirstName());
        user.setLast_name(request.getLastName());
        user.setTelephone(request.getTelephone());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword_hash(passwordEncoder.encode(request.getPassword()));
            user.setRole(1);
        } else {
            user.setPassword_hash(null);
            user.setRole(0);
        }

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return (List<User>) userRepository.findAll();
    }
}
