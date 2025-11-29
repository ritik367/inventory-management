package com.example.inventory.service;

import com.example.inventory.dto.AuthResponse;
import com.example.inventory.dto.UserLoginDto;
import com.example.inventory.dto.UserRegisterDto;

public interface AuthService {
    AuthResponse register(UserRegisterDto dto);
    AuthResponse login(UserLoginDto dto);
}
