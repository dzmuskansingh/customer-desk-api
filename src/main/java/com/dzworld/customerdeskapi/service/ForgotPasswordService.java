package com.dzworld.customerdeskapi.service;

import com.dzworld.customerdeskapi.dto.ForgotPasswordRequest;
import com.dzworld.customerdeskapi.dto.ResetPasswordRequest;
import com.dzworld.customerdeskapi.entity.DashboardUser;
import com.dzworld.customerdeskapi.entity.DashboardUserAuthDetails;
import com.dzworld.customerdeskapi.repository.DashboardUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ForgotPasswordService {

    @Autowired
    private OtpService otpService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private DashboardUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public boolean sendForgotPasswordOtp(String email) {
        // Check if user exists and is registered
        Optional<DashboardUser> userOpt = userRepository.findByEmail(email);
        
        if (!userOpt.isPresent() || !userOpt.get().getAuthDetails().getRegistered()) {
            // Don't reveal if user exists or not for security
            return true;
        }

        try {
            // Send OTP for password reset using forgot password email template
            String otp = otpService.generateOtp();
            otpService.saveOtp(email, otp);
            emailService.sendForgotPasswordOtpEmail(email, otp);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Failed to send OTP: " + e.getMessage());
        }
    }

    @Transactional
    public boolean resetPassword(ResetPasswordRequest request) {
        // Validate passwords match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        // Check if user exists
        Optional<DashboardUser> userOpt = userRepository.findByEmail(request.getEmail());
        
        if (!userOpt.isPresent() || !userOpt.get().getAuthDetails().getRegistered()) {
            throw new RuntimeException("User not found or not registered");
        }

        try {
            DashboardUser user = userOpt.get();
            DashboardUserAuthDetails authDetails = user.getAuthDetails();
            authDetails.setPassword(passwordEncoder.encode(request.getNewPassword()));
            user.setAuthDetails(authDetails);
            userRepository.save(user);
            
            // Mark all OTPs for this email as used after successful password reset
            otpService.markAllOtpsAsUsed(request.getEmail());
            
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Failed to reset password: " + e.getMessage());
        }
    }
}
