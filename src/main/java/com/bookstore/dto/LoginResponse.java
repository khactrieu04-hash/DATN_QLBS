package com.bookstore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String type = "Bearer";
    
    public LoginResponse(String token) {
        this.token = token;
    }
}
