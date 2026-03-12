package com.dzworld.customerdeskapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class OtpVerifyRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email should not be empty")
    private String email;

    @NotBlank(message = "OTP should not be empty")
    @Size(min = 6, max = 6, message = "OTP must be 6 digits")
    private String otpCode;

    public OtpVerifyRequest() {}

    public OtpVerifyRequest(String email, String otpCode) {
        this.email = email;
        this.otpCode = otpCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }
}
