package com.dzworld.customerdeskapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class RegisterRequest {

    @Email(message = "Invalid email")
    @NotBlank(message = "Email should not be empty")
    private String email;

    @NotBlank(message = "Password should not be empty")
    private String password;

    @Pattern(regexp = "Y|N", message = "customerDashboardAccess must be Y or N")
    @NotBlank(message = "customerDashboardAccess should not be empty")
    private String customerDashboardAccess;

    @NotBlank(message = "accessType should not be empty")
    private String accessType;

    private String firstName;
    private String lastName;

    public RegisterRequest() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCustomerDashboardAccess() {
        return customerDashboardAccess;
    }

    public void setCustomerDashboardAccess(String customerDashboardAccess) {
        this.customerDashboardAccess = customerDashboardAccess;
    }

    public String getAccessType() {
        return accessType;
    }

    public void setAccessType(String accessType) {
        this.accessType = accessType;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
