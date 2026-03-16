package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.entity.DashboardUser;
import com.dzworld.customerdeskapi.entity.DashboardUserAuthDetails;
import com.dzworld.customerdeskapi.repository.DashboardUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/email")
public class EmailCheckController {

    @Autowired
    private DashboardUserRepository userRepository;

    @GetMapping("/check")
    public ResponseEntity<?> checkEmail(@RequestParam String email) {
        Optional<DashboardUser> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "do not exist");
            return ResponseEntity.ok(response);
        }
        
        DashboardUserAuthDetails authDetails = userOpt.get().getAuthDetails();
        if (authDetails == null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "do not exist");
            return ResponseEntity.ok(response);
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("email", email);
        response.put("registered", authDetails.getRegistered());
        
        return ResponseEntity.ok(response);
    }
}
