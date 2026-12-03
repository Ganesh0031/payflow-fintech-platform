package com.example.payflow_backend.service.impl;

import com.example.payflow_backend.dto.UserRequestDto;
import com.example.payflow_backend.dto.UserResponseDto;
import com.example.payflow_backend.enity.User;
import com.example.payflow_backend.repository.UserRepository;
import com.example.payflow_backend.service.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private  final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
       if(userRepository.existsByEmail(userRequestDto.getEmail())){
           throw  new IllegalArgumentException("Email already exists");
       }
       User user=modelMapper.map(userRequestDto,User.class);
       user.setPassword(
               passwordEncoder.encode(userRequestDto.getPassword())
       );
       User savedUser=userRepository.save(user);
       return modelMapper.map(savedUser, UserResponseDto.class);
    }

    @Override
    @Transactional()
    public UserResponseDto getUserById(Long id) {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalArgumentException("User not found "+id));
        return  modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    @Transactional
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream().
                map(user->modelMapper.map(user, UserResponseDto.class))
                .toList();

    }
}
