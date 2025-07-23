package com.blog.apis.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.apis.dto.AuthRequest;
import com.blog.apis.dto.AuthResponse;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDto>> register(@Valid @RequestBody UserRequest userDto){
        UserDto user = authService.register(userDto);
        ApiResponse<UserDto> response = new ApiResponse<>("Registered successfully",true,user);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest authRequest){
        AuthResponse authResponse = authService.login(authRequest);
        ApiResponse<AuthResponse> response = new ApiResponse<>("Login successful", true, authResponse);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
