package com.application.backend.dto;

import com.application.backend.model.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDto {
    private Long id;
    private Integer companyId;
    private String email;
    private String username;
    private String displayName;
    private UserRole role;
    private Boolean isActive;
    private Integer companyRoleId;
    private LocalDateTime createdAt;
}