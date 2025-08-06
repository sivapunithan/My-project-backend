package com.splcode.login.dto;

import lombok.Data;

// ✅ This DTO will carry the username and password from frontend to backend
@Data
public class SignupRequest {
    private String username;
    private String password;
}
