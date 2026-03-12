package com.dzworld.customerdeskapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class OtpRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email should not be empty")
    private String email;

    public OtpRequest() {}

    public OtpRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
