package com.example.payflow_backend.service;

import com.example.payflow_backend.dto.LoginRequestDto;
import com.example.payflow_backend.dto.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto request);

    void logout(String token);
}
