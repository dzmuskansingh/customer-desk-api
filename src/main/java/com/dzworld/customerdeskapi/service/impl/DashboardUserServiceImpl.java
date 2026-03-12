package com.dzworld.customerdeskapi.service.impl;

import com.dzworld.customerdeskapi.dto.*;
import com.dzworld.customerdeskapi.entity.DashboardUser;
import com.dzworld.customerdeskapi.entity.DashboardUserAuthDetails;
import com.dzworld.customerdeskapi.exception.ResourceNotFoundException;
import com.dzworld.customerdeskapi.repository.DashboardUserRepository;
import com.dzworld.customerdeskapi.service.DashboardUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class DashboardUserServiceImpl implements DashboardUserService {

    @Autowired
    private DashboardUserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public DashboardUserResponse createUser(DashboardUserRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        DashboardUser user = new DashboardUser();
        user.setEmail(request.getEmail());
        user.setCustomerDashboardAccess(request.getCustomerDashboardAccess());
        user.setAccessType(request.getAccessType());

        // Create corresponding auth details entry
        DashboardUserAuthDetails authDetails = new DashboardUserAuthDetails();
        authDetails.setDashboardUser(user);
        authDetails.setRegistered(false);
        // Other fields (firstName, lastName, password) will be null/empty as requested
        
        user.setAuthDetails(authDetails);

        repository.save(user);

        return mapToResponse(user);
    }

    @Override
    public DashboardUserResponse registerUser(RegisterRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        DashboardUser user = new DashboardUser();
        user.setEmail(request.getEmail());
        user.setCustomerDashboardAccess(request.getCustomerDashboardAccess());
        user.setAccessType(request.getAccessType());

        // Create corresponding auth details entry with password
        DashboardUserAuthDetails authDetails = new DashboardUserAuthDetails();
        authDetails.setDashboardUser(user);
        authDetails.setRegistered(true);
        authDetails.setFirstName(request.getFirstName());
        authDetails.setLastName(request.getLastName());
        authDetails.setPassword(passwordEncoder.encode(request.getPassword()));
        
        user.setAuthDetails(authDetails);

        repository.save(user);

        return mapToResponse(user);
    }

    @Override
    public DashboardUserResponse getUserByEmail(String email) {
        DashboardUser user = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return mapToResponse(user);
    }

    @Override
    public Page<DashboardUserResponse> getAllUsers(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<DashboardUser> users = repository.findAll(pageable);

        return users.map(this::mapToResponse);
    }

    @Override
    public DashboardUserResponse updateUser(String email, DashboardUserRequest request) {

        DashboardUser user = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!email.equals(request.getEmail())
                && repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Update dashboard_user fields
        user.setEmail(request.getEmail());
        user.setCustomerDashboardAccess(request.getCustomerDashboardAccess());
        user.setAccessType(request.getAccessType());

        // Update dashboard_user_auth_details fields
        DashboardUserAuthDetails authDetails = user.getAuthDetails();
        if (authDetails == null) {
            authDetails = new DashboardUserAuthDetails();
            authDetails.setDashboardUser(user);
            user.setAuthDetails(authDetails);
        }

        if (request.getFirstName() != null) {
            authDetails.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            authDetails.setLastName(request.getLastName());
        }
        if (request.getPassword() != null && !request.getPassword().trim().isEmpty()) {
            authDetails.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        repository.save(user);

        return mapToResponse(user);
    }

    @Override
    public void deleteUser(String email) {

        DashboardUser user = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        repository.delete(user);
    }

    private DashboardUserResponse mapToResponse(DashboardUser user) {
        DashboardUserAuthDetails authDetails = user.getAuthDetails();
        
        return new DashboardUserResponse(
                user.getUserId(),
                null, // Don't include database ID
                user.getEmail(),
                user.getCustomerDashboardAccess(),
                user.getAccessType(),
                authDetails != null ? authDetails.getFirstName() : null,
                authDetails != null ? authDetails.getLastName() : null,
                authDetails != null ? authDetails.getRegistered() : false
        );
    }
}
