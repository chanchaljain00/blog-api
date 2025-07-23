package com.blog.apis.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blog.apis.dto.CategoryDto;
import com.blog.apis.dto.CategoryRequest;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@Valid @RequestBody CategoryRequest categoryDto){
        CategoryDto savedCategoryDto = categoryService.createCategory(categoryDto);
        ApiResponse<CategoryDto> response = new ApiResponse<>("Category created successfully",true,savedCategoryDto);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryDto>> getById(@PathVariable Long categoryId){
        CategoryDto categoryDto = categoryService.getCategoryById(categoryId);
        ApiResponse<CategoryDto> response = new ApiResponse<>("Data Retrieved Successfully.",true,categoryDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryDto>> updateCategory(@Valid @RequestBody CategoryRequest categoryDto,@PathVariable Long categoryId){
        CategoryDto updatedCategoryDto = categoryService.updateCategory(categoryDto,categoryId);
        ApiResponse<CategoryDto> response = new ApiResponse<>("Category Updated Successfully.",true,updatedCategoryDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<String>> deleteCategoryById(@PathVariable Long categoryId){
        categoryService.deleteCategory(categoryId);
        ApiResponse<String> response = new ApiResponse<>("Category Deleted Successfully.",true,categoryId.toString());
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    

    @Operation(summary = "Get all categories with pagination,sorting and searching")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CategoryDto>>> getAllCategory(
        @RequestParam(name="page",defaultValue = "1") int page,
        @RequestParam(name="size",defaultValue = "10") int size,
        @RequestParam(name="sort",defaultValue = "id") String sort,
        @RequestParam(name="direction",defaultValue = "desc") String direction,
        @RequestParam(name="search",defaultValue = "") String search
    ){
        PageResponse<CategoryDto> categories =  categoryService.getAllCategories(page-1, size, sort, direction, search);
        ApiResponse<PageResponse<CategoryDto>> response = new ApiResponse<>("Fetched Successfully.",true,categories);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }


}
