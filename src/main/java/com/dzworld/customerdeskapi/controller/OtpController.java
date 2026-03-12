package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.dto.OtpRequest;
import com.dzworld.customerdeskapi.dto.OtpResponse;
import com.dzworld.customerdeskapi.dto.OtpVerifyRequest;
import com.dzworld.customerdeskapi.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
public class OtpController {

    @Autowired
    private OtpService otpService;

    @PostMapping("/send")
    public ResponseEntity<OtpResponse> sendOtp(@Valid @RequestBody OtpRequest request) {
        try {
            otpService.sendOtp(request.getEmail());
            return ResponseEntity.ok(new OtpResponse("OTP sent successfully to " + request.getEmail(), true));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new OtpResponse("Failed to send OTP: " + e.getMessage(), false));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<OtpResponse> verifyOtp(@Valid @RequestBody OtpVerifyRequest request) {
        boolean isValid = otpService.verifyOtp(request.getEmail(), request.getOtpCode());
        
        if (isValid) {
            return ResponseEntity.ok(new OtpResponse("OTP verified successfully", true));
        } else {
            return ResponseEntity.badRequest().body(new OtpResponse("Invalid or expired OTP", false));
        }
    }
}
