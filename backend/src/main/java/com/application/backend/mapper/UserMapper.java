package com.application.backend.mapper;

import com.application.backend.dto.UserDto;
import com.application.backend.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    
    public UserDto toDto(User user) {
        if (user == null) return null;
        
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setCompanyId(user.getCompanyId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setDisplayName(user.getDisplayName());
        dto.setRole(user.getRole());
        dto.setIsActive(user.getIsActive());
        dto.setCompanyRoleId(user.getCompanyRoleId());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}