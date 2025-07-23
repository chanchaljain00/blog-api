package com.blog.apis.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blog.apis.dto.AuthRequest;
import com.blog.apis.dto.AuthResponse;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;
import com.blog.apis.entity.Role;
import com.blog.apis.entity.User;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.repository.RoleRepository;
import com.blog.apis.repository.UserRepository;
import com.blog.apis.service.AuthService;
import com.blog.apis.service.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl  implements AuthService {

    // Autowired dependencies like UserRepository, JwtService, PasswordEncoder, etc.
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        String email = authRequest.getEmail();
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(email, authRequest.getPassword())
        );

        UserDetails user = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }

    @Override
    public UserDto register(UserRequest userDto) {
        User user = modelMapper.map(userDto, User.class);
        Role role = roleRepository.findByName("ROLE_USER").orElseThrow(()->new ResourceNotFoundException("Role","name", "ROLE_USER"));
        user.getRoles().add(role);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        User user1 = userRepository.save(user);
        return modelMapper.map(user1, UserDto.class);
    }

    @Override
    public boolean validateToken(String token) {
        // Implement token validation logic
        return false; // Replace with actual validation logic
    }

    @Override
    public String refreshToken(String token) {
        // Implement token refresh logic
        return null; // Replace with actual token refresh logic
    }

    @Override
    public void logout(String token) {
        // Implement logout logic
    }

}
