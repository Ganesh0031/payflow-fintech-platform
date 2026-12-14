package com.example.payflow_backend.service.impl;

import com.example.payflow_backend.dto.LoginRequestDto;
import com.example.payflow_backend.dto.LoginResponseDto;
import com.example.payflow_backend.dto.UserResponseDto;
import com.example.payflow_backend.enity.RevokedToken;
import com.example.payflow_backend.enity.User;
import com.example.payflow_backend.repository.RevokedTokenRepository;
import com.example.payflow_backend.repository.UserRepository;
import com.example.payflow_backend.security.JwtService;
import com.example.payflow_backend.security.TokenHashUtil;
import com.example.payflow_backend.service.AuthService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RevokedTokenRepository revokedTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final ModelMapper modelMapper;

    public AuthServiceImpl(UserRepository userRepository, RevokedTokenRepository revokedTokenRepository, PasswordEncoder passwordEncoder, JwtService jwtService, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.revokedTokenRepository = revokedTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.modelMapper = modelMapper;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        User user=userRepository.findByEmail(request.getEmail()).
                orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
        if(!passwordEncoder.matches(request.getPassword(),
                user.getPassword())){
            throw new IllegalArgumentException("Invalid password");
        }
        String token=jwtService.generateToken(user.getEmail());
        UserResponseDto userResponse=
                modelMapper.map(user,UserResponseDto.class);
        return new LoginResponseDto(
                token,
                "Bearer",
                jwtService.getExpiration()/1000,
                userResponse
        );

    }

    @Override
    public void logout(String token) {
            if (!jwtService.isTokenValid(token)){
                throw new IllegalArgumentException("Invalid or expired token");

            }
            String tokenHash= TokenHashUtil.hashToken(token);
            if(!revokedTokenRepository.existsByTokenHash(tokenHash)){
                RevokedToken revokedToken=new RevokedToken();
                revokedToken.setTokenHash(tokenHash);
                LocalDateTime expiry=LocalDateTime.ofInstant(
                        jwtService.extractExpiration(token).toInstant(),
                        ZoneOffset.UTC
                );
                revokedToken.setExpireAt(expiry);
            }
    }
}
