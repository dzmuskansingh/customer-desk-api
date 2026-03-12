package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.dto.DashboardUserRequest;
import com.dzworld.customerdeskapi.dto.DashboardUserResponse;
import com.dzworld.customerdeskapi.service.DashboardUserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/userPrivelege")
public class DashboardUserController {

    @Autowired
    private DashboardUserService service;

    // =========================
    // ✅ CREATE
    // =========================
    @PostMapping("/addDashboardUser")
    public ResponseEntity<DashboardUserResponse> createUser(
            @Valid @RequestBody DashboardUserRequest request) {

        return ResponseEntity.ok(service.createUser(request));
    }

    // =========================
    // ✅ GET ALL
    // =========================
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return ResponseEntity.ok(service.getAllUsers(page, size));
    }

    // =========================
    // ✅ GET BY EMAIL
    // =========================
    @GetMapping("/user/userid")
    public ResponseEntity<DashboardUserResponse> getUserByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(service.getUserByEmail(email));
    }

    // =========================
    // ✅ PUT (FULL UPDATE)
    // =========================
    @PutMapping("/user")
    public ResponseEntity<DashboardUserResponse> updateUser(
            @RequestParam String email,
            @Valid @RequestBody DashboardUserRequest request) {

        return ResponseEntity.ok(service.updateUser(email, request));
    }

    // =========================
    // ✅ DELETE
    // =========================
    @DeleteMapping("/user")
    public ResponseEntity<?> deleteUser(@RequestParam String email) {

        service.deleteUser(email);
        return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
    }
}
