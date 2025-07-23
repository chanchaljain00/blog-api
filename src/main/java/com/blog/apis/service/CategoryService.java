package com.blog.apis.service;

import com.blog.apis.dto.CategoryDto;
import com.blog.apis.dto.CategoryRequest;
import com.blog.apis.payload.PageResponse;

public interface CategoryService {
    CategoryDto createCategory(CategoryRequest categoryDto);
    CategoryDto updateCategory(CategoryRequest categoryDto,Long id);
    void deleteCategory(Long id);
    CategoryDto getCategoryById(Long id);
    PageResponse<CategoryDto> getAllCategories(int Page,int size,String sortBy,String sortDir,String search);
}
