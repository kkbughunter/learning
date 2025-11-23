package com.application.backend.request;

import com.application.backend.model.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotNull
    private Integer companyId;
    
    private String email;
    private String username;
    
    @NotBlank
    private String password;
    
    private String displayName;
    
    @NotNull
    private UserRole role;
    
    private Integer companyRoleId;
}