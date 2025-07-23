package com.blog.apis.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotBlank(message="Name is required")
    @Size(min=3,max=250,message="Name must be between 3 and 250 characters")
    private String name;
    
    @NotBlank(message="Email is required")
    @Email(message="Enter valid email")
    private String email;

    @NotBlank(message="Password is required")
    @Size(min=6,message="Password must be at least 6 characters long")
    private String password;

    // private List<String> Roles;  
    private String about;
}
