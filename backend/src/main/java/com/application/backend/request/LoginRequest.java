package com.application.backend.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank
    private String identifier; // email or username
    
    @NotBlank
    private String password;
    
    @NotNull
    private Integer companyId;
}