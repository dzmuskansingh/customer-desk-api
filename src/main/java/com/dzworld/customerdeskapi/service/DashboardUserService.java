package com.dzworld.customerdeskapi.service;

import com.dzworld.customerdeskapi.dto.*;
import org.springframework.data.domain.Page;

public interface DashboardUserService {

    DashboardUserResponse createUser(DashboardUserRequest request);

    DashboardUserResponse registerUser(RegisterRequest request);

    DashboardUserResponse getUserByEmail(String email);

    Page<DashboardUserResponse> getAllUsers(int page, int size);

    DashboardUserResponse updateUser(String email, DashboardUserRequest request);

    void deleteUser(String email);
}
