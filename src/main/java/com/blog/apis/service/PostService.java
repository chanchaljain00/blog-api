package com.blog.apis.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PostDto;
import com.blog.apis.dto.PostRequest;
import com.blog.apis.payload.PageResponse;

public interface PostService {
    PostDto createPost(PostRequest postDto);
    PostDto updatePost(Long postId,PostRequest postDto);
    PostDto getPostById(Long postId);
    void deletePost(Long postId);

    PageResponse<PostDto> getAllPosts(int page,int pageSize,String sortBy,String sortDir,String search);
    PageResponse<PostDto> getPostsByCategory(Long categoryId,int page,int pageSize,String sortBy,String sortDir);
    PageResponse<PostDto> getPostsByUser(int page,int pageSize,String sortBy,String sortDir);
    
    List<PostDto> getLatestPostsByCategory(Long categoryId,int limit,String sortBy,String sortDir);
    List<PostDto> getLatestPostsByUser(int limit,String sortBy,String sortDir);
    List<PostDto> getLatestPosts(int limit, String sortBy, String sortDir);

    ImageDto uploadPostImage(Long postId,MultipartFile file);

}
