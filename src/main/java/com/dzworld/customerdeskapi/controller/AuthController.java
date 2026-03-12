package com.dzworld.customerdeskapi.controller;

import com.dzworld.customerdeskapi.dto.LoginRequest;
import com.dzworld.customerdeskapi.dto.LoginResponse;
import com.dzworld.customerdeskapi.dto.RegisterRequest;
import com.dzworld.customerdeskapi.dto.DashboardUserResponse;
import com.dzworld.customerdeskapi.dto.RefreshTokenRequest;
import com.dzworld.customerdeskapi.dto.RefreshTokenResponse;
import com.dzworld.customerdeskapi.dto.LogoutRequest;
import com.dzworld.customerdeskapi.dto.LogoutResponse;
import com.dzworld.customerdeskapi.service.DashboardUserService;
import com.dzworld.customerdeskapi.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private DashboardUserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String accessToken = jwtUtil.generateTokenWithRefresh(userDetails.getUsername());
            String refreshToken = jwtUtil.generateRefreshToken(userDetails.getUsername());

            return ResponseEntity.ok(new LoginResponse(accessToken, refreshToken, userDetails.getUsername()));
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid email or password");
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        try {
            String refreshToken = request.getRefreshToken();
            
            // Validate refresh token
            try {
                jwtUtil.extractUsername(refreshToken); // This will throw exception if token is invalid
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                    .body(new RefreshTokenResponse(null, null, "Invalid refresh token", false));
            }
            
            if (!jwtUtil.isRefreshToken(refreshToken)) {
                return ResponseEntity.badRequest()
                    .body(new RefreshTokenResponse(null, null, "Invalid refresh token", false));
            }
            
            String username = jwtUtil.extractUsername(refreshToken);
            String newAccessToken = jwtUtil.generateTokenWithRefresh(username);
            String newRefreshToken = jwtUtil.generateRefreshToken(username);
            
            return ResponseEntity.ok(new RefreshTokenResponse(newAccessToken, newRefreshToken, "Token refreshed successfully", true));
            
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new RefreshTokenResponse(null, null, "Failed to refresh token: " + e.getMessage(), false));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<DashboardUserResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(userService.registerUser(registerRequest));
    }

    @PostMapping("/logout")
    public ResponseEntity<LogoutResponse> logout(@Valid @RequestBody LogoutRequest logoutRequest) {
        try {
            String token = logoutRequest.getToken();
            
            // Validate the token first
            if (jwtUtil.validateToken(token)) {
                // In a real-world scenario, you would:
                // 1. Add the token to a blacklist/revoked tokens list
                // 2. Store in Redis or database with expiration time
                // 3. Or use JWT with shorter expiration + refresh tokens
                
                // For now, we'll just validate and return success
                // The client should discard the token
                return ResponseEntity.ok(new LogoutResponse("Logged out successfully", true));
            } else {
                return ResponseEntity.badRequest()
                    .body(new LogoutResponse("Invalid token", false));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new LogoutResponse("Logout failed: " + e.getMessage(), false));
        }
    }
}
