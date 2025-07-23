package com.blog.apis.service.impl;

import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.blog.apis.dto.CategoryDto;
import com.blog.apis.dto.CategoryRequest;
import com.blog.apis.entity.Category;
import com.blog.apis.entity.User;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.repository.CategoryRepository;
import com.blog.apis.service.CategoryService;
import com.blog.apis.utils.CurrentUserUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final CurrentUserUtils currentUserUtils;

    @Override
    public CategoryDto createCategory(CategoryRequest categoryDto) {
       Category category = modelMapper.map(categoryDto,Category.class);
       User user = currentUserUtils.getCurrentUser();
       category.setUser(user);
       Category savedCategory =categoryRepository.save(category);
       return modelMapper.map(savedCategory,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryRequest categoryDto,Long categoryId) {
        User user = currentUserUtils.getCurrentUser();
        Category category = categoryRepository.findByIdAndUser(categoryId,user);
        if(category == null){
            throw new ResourceNotFoundException("Category","ID",categoryId.toString());
        }
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        Category updatedCategory = categoryRepository.save(category);
        return modelMapper.map(updatedCategory,CategoryDto.class);
    }

    @Transactional
    @Override
    public void deleteCategory(Long id) {
        User user = currentUserUtils.getCurrentUser();
        categoryRepository.deleteByIdAndUser(id,user);
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
       User user = currentUserUtils.getCurrentUser();
       Category category = categoryRepository.findByIdAndUser(id,user);
       if(category==null){
        throw new ResourceNotFoundException("Category","ID",id.toString());
       }
       return modelMapper.map(category,CategoryDto.class);
    }

    @Override
    public PageResponse<CategoryDto> getAllCategories(int page,int size,String sortBy,String direction,String search) {
        Sort sort = direction.equalsIgnoreCase("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size,sort);

        User user = currentUserUtils.getCurrentUser();

        Page<Category> categories = search==null|| search.trim().isEmpty()?categoryRepository.findByUser(pageable,user):categoryRepository.findByTitleContainingIgnoreCaseAndUser(search, pageable,user);
        List<CategoryDto> categoryDtos = categories.getContent().stream().map(category->modelMapper.map(category,CategoryDto.class)).toList();

        return new PageResponse<>(categoryDtos,categories.getNumber()+1,categories.getSize(),
        categories.getTotalElements(),categories.getTotalPages(),categories.isLast(),categories.isFirst());
    }

}
