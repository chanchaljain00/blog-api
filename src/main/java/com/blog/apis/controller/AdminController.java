package com.blog.apis.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blog.apis.dto.RoleDto;
import com.blog.apis.dto.StatsResponse;
import com.blog.apis.dto.UpdateUserRequest;
import com.blog.apis.dto.UserDto;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.service.AdminService;
import com.blog.apis.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final AdminService adminService;

    @Operation(summary = "Get all users with pagination , sorting and searching")
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<PageResponse<UserDto>>> get(@RequestParam(name = "page",defaultValue = "1") int page,
        @RequestParam(name="size",defaultValue = "10") int size,
        @RequestParam(name="sort",defaultValue = "id") String sort,
        @RequestParam(name="order",defaultValue = "asc") String order,
        @RequestParam(name="search",defaultValue = "") String search) {
        PageResponse<UserDto> users = userService.getAll(page-1,size,sort,order,search);
        ApiResponse<PageResponse<UserDto>> response = new ApiResponse<>("User retrieved successfully",true,users);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id){
        userService.deleteUser(id);
        ApiResponse<String> response = new ApiResponse<>("User deleted successfully",true,id.toString());
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/users/{userId}/role")
    public ResponseEntity<ApiResponse<UserDto>> changeUserRole(@PathVariable Long userId,@Valid @RequestBody RoleDto role){
        UserDto userDto = userService.updateRole(userId,role);
        ApiResponse<UserDto> response = new ApiResponse<>("User role updated successfully",true,userDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getById(@PathVariable Long id){
        UserDto userDto  = userService.getUserById(id);
        ApiResponse<UserDto> response = new ApiResponse<>("User found successfully",true,userDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<ApiResponse<UserDto>> update(@Valid @RequestBody UpdateUserRequest userDto,@PathVariable Long id){
        UserDto updatedUser = userService.updateUser(userDto, id);
        ApiResponse<UserDto> response = new ApiResponse<>("User updated successfully",true,updatedUser);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<StatsResponse>> getStats(){
        StatsResponse statsResponse = adminService.getStats();
        ApiResponse<StatsResponse> response = new ApiResponse<>("Data retrieved successfully",true,statsResponse);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
