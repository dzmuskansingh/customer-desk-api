package com.dzworld.customerdeskapi.dto;
import lombok.Getter;

@Getter
public class DashboardUserResponse {

    private String userId;
    private Integer id;
    private String email;
    private String customerDashboardAccess;
    private String accessType;

    // constructor
    public DashboardUserResponse(String userId, Integer id, String email,
                                 String customerDashboardAccess,
                                 String accessType) {
        this.userId = userId;
        this.id = id;
        this.email = email;
        this.customerDashboardAccess = customerDashboardAccess;
        this.accessType = accessType;
    }

    // getters
}
