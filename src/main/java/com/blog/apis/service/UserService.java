package com.blog.apis.service;

import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PasswordUpdateRequest;
import com.blog.apis.dto.RoleDto;
import com.blog.apis.dto.UpdateUserRequest;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;
import com.blog.apis.payload.PageResponse;

public interface UserService {
    public PageResponse<UserDto> getAll(int page,int size,String sort,String order,String search);
    
    public UserDto saveUser(UserRequest user);
    
    public UserDto updateUser(UpdateUserRequest user,Long id);

    public void deleteUser(Long id);

    public UserDto getUserById(Long id);

    public Optional<UserDto> getUserByEmail(String email);

    public UserDto getCurrentUser();

    public UserDto updateCurrentUserProfile(UpdateUserRequest userRequest);

    public void updatePassword(PasswordUpdateRequest request);

    public ImageDto uploadUserProfileImage(MultipartFile file);

    public void deleteCurrentUserProfile();

    public UserDto updateRole(Long userId,RoleDto roleDto);
}
