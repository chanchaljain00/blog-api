package com.blog.apis.controller;


import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PostDto;
import com.blog.apis.dto.PostRequest;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.service.FileService;
import com.blog.apis.service.PostService;
import com.blog.apis.validation.ValidImage;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final FileService fileService;

    @Value("${project.image}")
    private String imagePath;
 
    @PostMapping
    public ResponseEntity<ApiResponse<PostDto>> createPost(@Valid @RequestBody PostRequest postDto){
        PostDto createDto = postService.createPost(postDto);
        ApiResponse<PostDto> response = new ApiResponse<>("Post created successfully",true,createDto);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<ApiResponse<PostDto>> updatePost(@Valid @RequestBody PostRequest postDto,@PathVariable Long postId){
        PostDto updateDto = postService.updatePost(postId, postDto);
        ApiResponse<PostDto> response = new ApiResponse<>("Post updated successfully",true,updateDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<ApiResponse<PostDto>> getPostById(@PathVariable Long postId){
        PostDto postDto = postService.getPostById(postId);
        ApiResponse<PostDto> response = new ApiResponse<>("Post retrieved successfully",true,postDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<ApiResponse<String>> deletePost(@PathVariable Long postId){
        postService.deletePost(postId);
        ApiResponse<String> response = new ApiResponse<>("Post deleted successfully", true, "Post with ID " + postId + " has been deleted.");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Get all posts of current logged in user with pagination,sorting & searching")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PostDto>>> getAllPosts(
        @RequestParam(name="page",defaultValue = "1") int page,
        @RequestParam(name="size",defaultValue = "10") int pageSize,
        @RequestParam(name="sort",defaultValue = "id") String sortBy,
        @RequestParam(name="order",defaultValue = "desc") String sortDir,
        @RequestParam(name="search",defaultValue = "") String search
    ){
        PageResponse<PostDto> posts = postService.getAllPosts(page-1,pageSize,sortBy,sortDir,search);
        ApiResponse<PageResponse<PostDto>> response = new ApiResponse<>("Posts retrieved successfully",true,posts);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get posts by category of current logged in user with pagination & sorting")
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<PageResponse<PostDto>>> getPostsByCategory(
        @PathVariable Long categoryId,
        @RequestParam(name="page",defaultValue = "1") int page,
        @RequestParam(name="size",defaultValue = "10") int pageSize,
        @RequestParam(name="sort",defaultValue = "id") String sortBy,
        @RequestParam(name="order",defaultValue = "desc") String sortDir
    ){
        PageResponse<PostDto> posts = postService.getPostsByCategory(categoryId,page-1,pageSize,sortBy,sortDir);
        ApiResponse<PageResponse<PostDto>> response = new ApiResponse<>("Posts by category retrieved successfully",true,posts);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get posts of current logged in user with pagination & sorting")
    @GetMapping("/user")
    public ResponseEntity<ApiResponse<PageResponse<PostDto>>> getPostsByUser(
        @RequestParam(name="page",defaultValue="1") int page,
        @RequestParam(name="pageSize",defaultValue = "10") int pageSize,
        @RequestParam(name="sortBy",defaultValue = "id") String sortBy,
        @RequestParam(name="sortDir",defaultValue = "desc") String sortDir
    ){
        PageResponse<PostDto> posts = postService.getPostsByUser(page-1, pageSize, sortBy, sortDir);
        ApiResponse<PageResponse<PostDto>> response = new ApiResponse<>("Posts by user retrieved successfully",true,posts);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get latest posts of current logged in user with sorting")
    @GetMapping("/latest/user")
    public ResponseEntity<ApiResponse<List<PostDto>>> getLatestPostByUser(
        @RequestParam(name="limit" ,defaultValue = "10") int limit,
        @RequestParam(name="sortBy",defaultValue = "createdAt") String sortBy,
        @RequestParam(name="sortDir",defaultValue = "desc") String sortDir
    ){
       List<PostDto> posts = postService.getLatestPostsByUser(limit, sortBy, sortDir);
       ApiResponse<List<PostDto>> response = new ApiResponse<>("Latest posts retrieved successfully",true,posts);
       return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get latest posts by category of current logged in user with sorting")
    @GetMapping("/latest/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<PostDto>>> getLatestPostByCategory(
        @RequestParam(name="limit",defaultValue = "10") int limit,
        @RequestParam(name="sortBy",defaultValue = "createdAt") String sortBy,
        @RequestParam(name="sortDir",defaultValue = "desc") String sortDir,
        @PathVariable Long categoryId
    ){
        List<PostDto> posts = postService.getLatestPostsByCategory(categoryId, limit, sortBy, sortDir);
        ApiResponse<List<PostDto>> response = new ApiResponse<>("Latest posts by category retrieved successfully",true,posts);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get global latest posts with sorting")
    @GetMapping("/latest")
    public ResponseEntity<ApiResponse<List<PostDto>>> getLatestPosts(
        @RequestParam(name="limit",defaultValue = "10") int limit,
        @RequestParam(name="sortBy",defaultValue = "createdAt") String sortBy,
        @RequestParam(name="sortDir",defaultValue = "desc") String sortDir
    ){
        List<PostDto> posts = postService.getLatestPosts(limit, sortBy, sortDir);
        ApiResponse<List<PostDto>> response = new ApiResponse<>("Latest post retrieved successfully",true,posts);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping(value="{postId}/image/upload",consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ImageDto>> uploadPostImage(@PathVariable Long postId,
    @Valid @ValidImage @RequestParam(name="image") MultipartFile image) throws Exception{
        ImageDto imageDto = postService.uploadPostImage(postId,image);
        ApiResponse<ImageDto> response = new ApiResponse<>("Image uploaded successfully",true,imageDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping(value="image/{imageName}",produces = MediaType.IMAGE_JPEG_VALUE)
    public void downloadImage(@PathVariable String imageName,HttpServletResponse response) throws Exception{
        InputStream resource = fileService.getResource(imagePath, imageName);
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource,response.getOutputStream());
    }

}
