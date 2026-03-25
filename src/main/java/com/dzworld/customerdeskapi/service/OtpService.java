package com.dzworld.customerdeskapi.service;

import com.dzworld.customerdeskapi.entity.Otp;
import com.dzworld.customerdeskapi.repository.OtpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    public String generateOtp() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder otp = new StringBuilder();
        Random random = new Random();
        
        for (int i = 0; i < 6; i++) {
            otp.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        return otp.toString();
    }

    @Transactional
    public void sendOtp(String email) {
        // Mark all existing OTPs for this email as used
        otpRepository.markAllOtpsAsUsed(email);
        
        // Generate new OTP
        String otpCode = generateOtp();
        
        // Save new OTP
        Otp otp = new Otp(email, otpCode);
        otpRepository.save(otp);
        
        // Send OTP via email
        emailService.sendOtpEmail(email, otpCode);
    }

    public boolean verifyOtp(String email, String otpCode) {
        Optional<Otp> otpOpt = otpRepository.findByEmailAndOtpCodeAndIsUsedFalse(email, otpCode);
        
        if (otpOpt.isEmpty()) {
            return false;
        }
        
        Otp otp = otpOpt.get();
        
        // Check if OTP is expired
        if (otp.isExpired()) {
            return false;
        }
        
        // Mark OTP as used
        otp.setIsUsed(true);
        otpRepository.save(otp);
        
        return true;
    }

    @Transactional
    public void cleanupExpiredOtps() {
        otpRepository.deleteExpiredOtps();
    }

    @Transactional
    public void markAllOtpsAsUsed(String email) {
        otpRepository.markAllOtpsAsUsed(email);
    }

    @Transactional
    public void saveOtp(String email, String otpCode) {
        // Mark all existing OTPs for this email as used
        otpRepository.markAllOtpsAsUsed(email);
        
        // Save new OTP
        Otp otp = new Otp(email, otpCode);
        otpRepository.save(otp);
    }
}
