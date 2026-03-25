package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.dto.ForgotPasswordRequest;
import com.dzworld.customerdeskapi.dto.ForgotPasswordResponse;
import com.dzworld.customerdeskapi.dto.ResetPasswordRequest;
import com.dzworld.customerdeskapi.service.ForgotPasswordService;
import com.dzworld.customerdeskapi.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/forgot-password")
public class ForgotPasswordController {

    @Autowired
    private ForgotPasswordService forgotPasswordService;

    @Autowired
    private OtpService otpService;

    /**
     * API 1: Send OTP for forgot password
     * POST /api/forgot-password/send-otp
     */
    @PostMapping("/send-otp")
    public ResponseEntity<ForgotPasswordResponse> sendForgotPasswordOtp(@Valid @RequestBody ForgotPasswordRequest request) {
        try {
            boolean success = forgotPasswordService.sendForgotPasswordOtp(request.getEmail());
            
            if (success) {
                return ResponseEntity.ok(new ForgotPasswordResponse("OTP sent to your email address", true));
            } else {
                return ResponseEntity.badRequest()
                    .body(new ForgotPasswordResponse("Failed to send OTP", false));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ForgotPasswordResponse("Error: " + e.getMessage(), false));
        }
    }

    /**
     * API 2: Verify OTP (reusing existing OTP verification)
     * POST /api/otp/verify (already exists)
     */

    /**
     * API 3: Reset password
     * POST /api/forgot-password/reset
     */
    @PostMapping("/reset")
    public ResponseEntity<ForgotPasswordResponse> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        try {
            boolean success = forgotPasswordService.resetPassword(request);
            
            if (success) {
                return ResponseEntity.ok(new ForgotPasswordResponse("Password reset successfully", true));
            } else {
                return ResponseEntity.badRequest()
                    .body(new ForgotPasswordResponse("Failed to reset password", false));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ForgotPasswordResponse("Error: " + e.getMessage(), false));
        }
    }
}
