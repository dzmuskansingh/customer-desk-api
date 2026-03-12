package com.dzworld.customerdeskapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardUserRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email should not be empty")
    private String email;

    @Pattern(regexp = "Y|N", message = "customerDashboardAccess must be Y or N")
    @NotBlank(message = "customerDashboardAccess should not be empty")
    private String customerDashboardAccess;

    @NotBlank(message = "accessType should not be empty")
    private String accessType;

    // Fields from dashboard_user_auth_details
    private String firstName;
    private String lastName;
    private String password;

    // getters & setters
}
