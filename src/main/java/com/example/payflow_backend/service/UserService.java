package com.example.payflow_backend.service;

import com.example.payflow_backend.dto.UserRequestDto;
import com.example.payflow_backend.dto.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
        UserResponseDto createUser(UserRequestDto userRequestDto);
        UserResponseDto getUserById(Long id);
        List<UserResponseDto> getAllUsers();
}
