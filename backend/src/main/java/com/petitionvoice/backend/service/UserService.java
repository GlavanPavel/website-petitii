package com.petitionvoice.backend.service;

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
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(UserRegistrationRequest request) {
        User user = new User();
        UserDetails userDetails = new UserDetails();

        user.setFirst_name(request.getFirstName());
        user.setLast_name(request.getLastName());

        userDetails.setEmail(request.getEmail());
        userDetails.setTelephone(request.getTelephone());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            userDetails.setPassword_hash(passwordEncoder.encode(request.getPassword()));
            user.setRole(Role.REGISTERED_USER);
        } else {
            userDetails.setPassword_hash(null);
            user.setRole(Role.GUEST_USER);
        }

        // link intre cele 2 entitati
        user.setUserDetails(userDetails);
        userDetails.setUser(user);

        User savedUser = userRepository.save(user);
        // CascadeType.ALL va salva UserDetails automat
        return convertToUserResponse(savedUser);
    }

    public List<UserResponse> getAllUsers() {
        return StreamSupport.stream(userRepository.findAll().spliterator(), false)
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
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