package com.blog.apis.service;

import com.blog.apis.dto.AuthRequest;
import com.blog.apis.dto.AuthResponse;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;

public interface 
AuthService {
    AuthResponse login(AuthRequest authRequest);
    
    UserDto register(UserRequest userDto);
    
    boolean validateToken(String token);
    
    String refreshToken(String token);
    
    void logout(String token);
}



























