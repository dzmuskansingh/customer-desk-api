package com.dzworld.customerdeskapi.service.impl;

import com.dzworld.customerdeskapi.entity.DashboardUser;
import com.dzworld.customerdeskapi.entity.DashboardUserAuthDetails;
import com.dzworld.customerdeskapi.repository.DashboardUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private DashboardUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        DashboardUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        DashboardUserAuthDetails authDetails = user.getAuthDetails();
        if (authDetails == null || authDetails.getPassword() == null) {
            throw new UsernameNotFoundException("User authentication details not found for email: " + email);
        }

        return User.builder()
                .username(user.getEmail())
                .password(authDetails.getPassword())
                .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")))
                .build();
    }
}
