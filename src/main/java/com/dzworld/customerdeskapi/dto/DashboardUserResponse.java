package com.dzworld.customerdeskapi.dto;
import lombok.Getter;

@Getter
public class DashboardUserResponse {

    private String userId;
    private String email;
    private String customerDashboardAccess;
    private String accessType;
    private String firstName;
    private String lastName;
    private Boolean registered;

    // constructor
    public DashboardUserResponse(String userId, Integer id, String email,
                                 String customerDashboardAccess,
                                 String accessType,
                                 String firstName,
                                 String lastName,
                                 Boolean registered) {
        this.userId = userId;
        this.email = email;
        this.customerDashboardAccess = customerDashboardAccess;
        this.accessType = accessType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.registered = registered;
    }

    // getters
}
