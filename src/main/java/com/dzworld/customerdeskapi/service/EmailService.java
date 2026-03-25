package com.dzworld.customerdeskapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your OTP Verification Code");
        message.setText("Your One-Time Password (OTP) is: " + otp + "\n\n" +
                       "This OTP will expire in 2 minutes.\n" +
                       "Please do not share this OTP with anyone.");
        
        mailSender.send(message);
    }

    public void sendForgotPasswordOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Password Reset OTP");
        message.setText("You requested a password reset. Your OTP is: " + otp + "\n\n" +
                       "This OTP will expire in 2 minutes.\n" +
                       "Use this OTP to reset your password.\n" +
                       "If you didn't request this, please ignore this email.\n" +
                       "Please do not share this OTP with anyone.");
        
        mailSender.send(message);
    }
}
