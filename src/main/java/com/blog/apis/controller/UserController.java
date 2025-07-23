package com.blog.apis.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PasswordUpdateRequest;
import com.blog.apis.dto.UpdateUserRequest;
import com.blog.apis.dto.UserDto;
import com.blog.apis.dto.UserRequest;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.service.UserService;
import com.blog.apis.validation.ValidImage;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserDto>> save(@Valid @RequestBody UserRequest userDto){
        UserDto user = userService.saveUser(userDto);
        ApiResponse<UserDto> response = new ApiResponse<>("User created successfully",true,user);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
   
    @Operation(summary = "Get loggedin user details")
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserDto>> getCurrentUserProfile(){
        UserDto user = userService.getCurrentUser();
        ApiResponse<UserDto> response = new ApiResponse<>("User profile fetched successfully",true,user);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Update loggedin user profile details")
    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<UserDto>> updateCurrentUserProfile(@Valid @RequestBody UpdateUserRequest userRequest){
        UserDto user = userService.updateCurrentUserProfile(userRequest);
        ApiResponse<UserDto> response = new ApiResponse<>("Profile updated successfully",true,user);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Change loggedin user password")
    @PutMapping("/profile/password")
    public ResponseEntity<ApiResponse<Object>> updatePassword(@RequestBody PasswordUpdateRequest passwordRequest){
        userService.updatePassword(passwordRequest);
        ApiResponse<Object> response = new ApiResponse<>("Password changed successfully",true,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping(value="/profile/image",consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ImageDto>> uploadUserProfileImage(@Valid @ValidImage @RequestParam(name="image") MultipartFile image) throws Exception{
       ImageDto newImage = userService.uploadUserProfileImage(image);
       ApiResponse<ImageDto> response = new ApiResponse<>("Image uploaded successfully",true,newImage);
       return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/profile")
    public ResponseEntity<ApiResponse<Object>> deleteCurrentUserProfile(){
        userService.deleteCurrentUserProfile();
        ApiResponse<Object> response = new ApiResponse<>("User profile deleted successfully",true,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
