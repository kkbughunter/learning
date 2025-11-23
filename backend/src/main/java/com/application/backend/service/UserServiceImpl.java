package com.application.backend.service;

import com.application.backend.mapper.UserMapper;
import com.application.backend.model.User;
import com.application.backend.model.UserRole;
import com.application.backend.repository.UserRepository;
import com.application.backend.request.LoginRequest;
import com.application.backend.request.RegisterRequest;
import com.application.backend.response.AuthResponse;
import com.application.backend.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    private final UserMapper userMapper;
    
    @Override
    public AuthResponse register(RegisterRequest request) {
        // Validate unique constraints
        if (request.getRole() == UserRole.ADMIN && request.getEmail() != null) {
            if (userRepository.existsByEmailAndCompanyId(request.getEmail(), request.getCompanyId())) {
                throw new RuntimeException("Email already exists for this company");
            }
        } else if (request.getRole() == UserRole.EMPLOYEE && request.getUsername() != null) {
            if (userRepository.existsByUsernameAndCompanyId(request.getUsername(), request.getCompanyId())) {
                throw new RuntimeException("Username already exists for this company");
            }
        }
        
        User user = new User();
        user.setCompanyId(request.getCompanyId());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setDisplayName(request.getDisplayName());
        user.setRole(request.getRole());
        user.setCompanyRoleId(request.getCompanyRoleId());
        
        user = userRepository.save(user);
        
        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);
        
        return new AuthResponse(accessToken, refreshToken, userMapper.toDto(user));
    }
    
    @Override
    public AuthResponse login(LoginRequest request) {
        User user = findByIdentifierAndCompanyId(request.getIdentifier(), request.getCompanyId());
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);
        
        return new AuthResponse(accessToken, refreshToken, userMapper.toDto(user));
    }
    
    @Override
    public AuthResponse refreshToken(String refreshToken) {
        String username = jwtUtil.extractUsername(refreshToken);
        UserDetails userDetails = loadUserByUsername(username);
        
        if (jwtUtil.validateToken(refreshToken, userDetails)) {
            String newAccessToken = jwtUtil.generateAccessToken(userDetails);
            String newRefreshToken = jwtUtil.generateRefreshToken(userDetails);
            
            User user = (User) userDetails;
            return new AuthResponse(newAccessToken, newRefreshToken, userMapper.toDto(user));
        }
        
        throw new RuntimeException("Invalid refresh token");
    }
    
    @Override
    public User findByIdentifierAndCompanyId(String identifier, Integer companyId) {
        // Try email first (for ADMIN)
        return userRepository.findByEmailAndCompanyId(identifier, companyId)
            .orElseGet(() -> userRepository.findByUsernameAndCompanyId(identifier, companyId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found")));
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // This method is called by Spring Security, username here is the actual username/email
        // We need to find user across all companies since we don't have company context here
        return userRepository.findAll().stream()
            .filter(user -> username.equals(user.getEmail()) || username.equals(user.getUsername()))
            .findFirst()
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}