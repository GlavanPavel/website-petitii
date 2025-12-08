package com.petitionvoice.backend.services;

import com.petitionvoice.backend.dto.User.LoginRequest;
import com.petitionvoice.backend.dto.User.UserDetailsResponse;
import com.petitionvoice.backend.dto.User.UserResponse;
import com.petitionvoice.backend.enums.Role;
import com.petitionvoice.backend.model.UserDetails; // Import UserDetails
import org.springframework.stereotype.Service;
import com.petitionvoice.backend.dto.User.UserRegistrationRequest;
import com.petitionvoice.backend.model.User;
import com.petitionvoice.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        return StreamSupport.stream(userRepository.findAll().spliterator(), false)
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Integer id) {
        return userRepository.findById(id)
                .map(this::convertToUserResponse)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }


    private UserResponse convertToUserResponse(User user) {
        // create and set UserDetails DTO
        UserDetailsResponse userDetails = new UserDetailsResponse();
        userDetails.setId(user.getUserDetails().getId());
        userDetails.setEmail(user.getUserDetails().getEmail());
        userDetails.setTelephone(user.getUserDetails().getTelephone());

        UserResponse userDTO = new UserResponse();
        userDTO.setId(user.getId());
        userDTO.setFirstName(user.getFirst_name());
        userDTO.setLastName(user.getLast_name());
        userDTO.setRole(user.getRole());
        userDTO.setUserDetails(userDetails);

        return userDTO;
    }
}