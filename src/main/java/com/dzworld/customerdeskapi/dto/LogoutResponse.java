package com.dzworld.customerdeskapi.dto;

import lombok.Getter;

@Getter
public class LogoutResponse {
    private String message;
    private boolean success;
    
    public LogoutResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }
}
