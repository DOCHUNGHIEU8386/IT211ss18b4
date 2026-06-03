package com.example.it211ss18b3.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String phone;
    private String email;
    private String password;
}