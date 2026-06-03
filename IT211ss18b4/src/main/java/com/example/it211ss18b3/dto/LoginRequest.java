package com.example.it211ss18b3.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}