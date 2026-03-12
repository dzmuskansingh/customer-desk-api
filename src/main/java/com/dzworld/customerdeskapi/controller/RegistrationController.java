package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.dto.RegistrationRequest;
import com.dzworld.customerdeskapi.dto.RegistrationResponse;
import com.dzworld.customerdeskapi.entity.DashboardUser;
import com.dzworld.customerdeskapi.entity.DashboardUserAuthDetails;
import com.dzworld.customerdeskapi.repository.DashboardUserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    @Autowired
    private DashboardUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/complete")
    public ResponseEntity<RegistrationResponse> completeRegistration(@Valid @RequestBody RegistrationRequest request) {
        try {
            // Find user by email
            Optional<DashboardUser> userOpt = userRepository.findByEmail(request.getEmail());
            
            if (userOpt.isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new RegistrationResponse("User not found with email: " + request.getEmail(), false));
            }

            DashboardUser user = userOpt.get();
            DashboardUserAuthDetails authDetails = user.getAuthDetails();

            if (authDetails == null) {
                return ResponseEntity.badRequest()
                    .body(new RegistrationResponse("Authentication details not found for user", false));
            }

            // Update user details
            authDetails.setFirstName(request.getFirstName());
            authDetails.setLastName(request.getLastName());
            authDetails.setPassword(passwordEncoder.encode(request.getPassword()));
            authDetails.setRegistered(true);

            // Save the updated auth details
            userRepository.save(user);

            return ResponseEntity.ok(new RegistrationResponse("Registration completed successfully", true));

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new RegistrationResponse("Failed to complete registration: " + e.getMessage(), false));
        }
    }
}
