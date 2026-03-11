package com.dzworld.customerdeskapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dashboard_user_auth_details")
public class DashboardUserAuthDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dash_user_detail_id")
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "registered")
    private Boolean registered = false;

    @Column(name = "passwrd")
    private String password;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "email", referencedColumnName = "email", unique = true)
    private DashboardUser dashboardUser;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Boolean getRegistered() { return registered; }
    public void setRegistered(Boolean registered) { this.registered = registered; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public DashboardUser getDashboardUser() { return dashboardUser; }
    public void setDashboardUser(DashboardUser dashboardUser) { this.dashboardUser = dashboardUser; }
}
