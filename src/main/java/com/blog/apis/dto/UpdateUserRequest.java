package com.blog.apis.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserRequest {
    @NotBlank(message="Name is required")
    @Size(min=3,max=250,message="Name must be between 3 and 250 characters")
    private String name;

    // private List<String> Roles;  
    private String about;
}
