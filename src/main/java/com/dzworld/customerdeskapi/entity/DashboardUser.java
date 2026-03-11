package com.dzworld.customerdeskapi.entity;

import com.github.f4b6a3.ulid.UlidCreator;
import jakarta.persistence.*;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "dashboard_user")
public class DashboardUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", unique = true)
    private String userId;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email should not be empty")
    @Column(nullable = false, unique = true)
    private String email;

    @Pattern(regexp = "Y|N", message = "customerDashboardAccess must be Y or N")
    @NotBlank(message = "customerDashboardAccess should not be empty")
    @Column(name = "customer_dashboard_access", nullable = false, length = 1)
    private String customerDashboardAccess;

    @NotBlank(message = "accessType should not be empty")
    @Column(name = "access_type", nullable = false)
    private String accessType;

    @OneToOne(mappedBy = "dashboardUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private DashboardUserAuthDetails authDetails;

    @PrePersist
    protected void onCreate() {
        if (userId == null) {
            userId = UlidCreator.getUlid().toString();
        }
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCustomerDashboardAccess() { return customerDashboardAccess; }
    public void setCustomerDashboardAccess(String customerDashboardAccess) { this.customerDashboardAccess = customerDashboardAccess; }

    public String getAccessType() { return accessType; }
    public void setAccessType(String accessType) { this.accessType = accessType; }

    public DashboardUserAuthDetails getAuthDetails() { return authDetails; }
    public void setAuthDetails(DashboardUserAuthDetails authDetails) { this.authDetails = authDetails; }
}
