package com.application.backend.service;

import com.application.backend.model.User;
import com.application.backend.request.LoginRequest;
import com.application.backend.request.RegisterRequest;
import com.application.backend.response.AuthResponse;

import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(String refreshToken);
    User findByIdentifierAndCompanyId(String identifier, Integer companyId);
}