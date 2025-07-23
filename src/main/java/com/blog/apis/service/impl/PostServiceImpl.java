package com.blog.apis.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.dto.ImageDto;
import com.blog.apis.dto.PostDto;
import com.blog.apis.dto.PostRequest;
import com.blog.apis.entity.Category;
import com.blog.apis.entity.Post;
import com.blog.apis.entity.User;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.payload.PageResponse;
import com.blog.apis.repository.CategoryRepository;
import com.blog.apis.repository.PostRepository;
import com.blog.apis.service.FileService;
import com.blog.apis.service.PostService;
import com.blog.apis.utils.CurrentUserUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CurrentUserUtils currentUserUtils;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    private final FileService fileService;

    @Value("${project.image}")
    private String imagePath;

    @Transactional
    @Override
    public PostDto createPost(PostRequest postDto) {
        User user = currentUserUtils.getCurrentUser();

        Long categoryId = postDto.getCategoryId();
        Category category = categoryRepository.findByIdAndUser(categoryId,user);
        if(category==null) throw new ResourceNotFoundException("Category","ID",categoryId.toString());
       
        Post post = new Post();
        post.setContent(postDto.getContent());
        post.setCategory(category);
        post.setTitle(postDto.getTitle());

        // Post post = modelMapper.map(postDto,Post.class);
        // post.setCategory(category);
        post.setUser(currentUserUtils.getCurrentUser());
        Post savedPost = postRepository.save(post);

        return modelMapper.map(savedPost,PostDto.class);
    }

    @Transactional
    @Override
    public PostDto updatePost(Long postId, PostRequest postDto) {
        User user = currentUserUtils.getCurrentUser();

        Post post = postRepository.findByIdAndUser(postId,user);
        if(post==null) throw new ResourceNotFoundException("Post","ID",postId.toString());

        Long categoryId = postDto.getCategoryId();
        Category category = categoryRepository.findByIdAndUser(categoryId,user);
        if(category==null) throw new ResourceNotFoundException("Category","ID",categoryId.toString());
                
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setCategory(category);
        post.setUser(user);

        Post updatedPost = postRepository.save(post);
        return modelMapper.map(updatedPost,PostDto.class);
    }

    @Override
    public PostDto getPostById(Long postId) {
        User user = currentUserUtils.getCurrentUser();
        Post post = postRepository.findByIdAndUser(postId,user);
        
        if(post==null){
            throw new ResourceNotFoundException("Post","Id",postId.toString());
        }

        return modelMapper.map(post,PostDto.class);  
    }

    @Transactional
    @Override
    public void deletePost(Long postId) {
       User user = currentUserUtils.getCurrentUser();
       postRepository.deleteByIdAndUser(postId,user);
    }

    @Override
    public PageResponse<PostDto> getAllPosts(int page, int pageSize, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,pageSize,sort);
        User user = currentUserUtils.getCurrentUser();
        Page<Post> posts = search==null || search.trim().isEmpty()?postRepository.findByUser(user,pageable):postRepository.findByTitleContainingIgnoreCaseAndUser(search,pageable,user);
        List<PostDto> postDtos = posts.getContent().stream().map(post->modelMapper.map(post,PostDto.class)).toList();

        return new PageResponse<>(postDtos,posts.getNumber()+1,posts.getSize(),
        posts.getTotalElements(),posts.getTotalPages(),posts.isLast(),posts.isFirst());

    }

    @Override
    public PageResponse<PostDto> getPostsByCategory(Long categoryId, int page, int pageSize, String sortBy,
            String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,pageSize,sort);
        User user = currentUserUtils.getCurrentUser();
        Page<Post> posts = postRepository.findByCategoryIdAndUser(categoryId, pageable, user);
        List<PostDto> postDtos = posts.getContent().stream().map(post->modelMapper.map(post,PostDto.class)).toList();

        return new PageResponse<>(postDtos,posts.getNumber()+1,posts.getSize(),posts.getTotalElements(),
        posts.getTotalPages(),posts.isLast(),posts.isFirst());
    }

    @Override
    public PageResponse<PostDto> getPostsByUser(int page, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, pageSize, sort);
        User user = currentUserUtils.getCurrentUser();
        Page<Post> posts = postRepository.findByUser(user, pageable);
        List<PostDto> postDtos = posts.getContent().stream().map(post-> modelMapper.map(post, PostDto.class)).toList();
        return new PageResponse<>(postDtos, posts.getNumber()+1, posts.getSize(),
                posts.getTotalElements(), posts.getTotalPages(), posts.isLast(), posts.isFirst());
    }

    @Override
    public List<PostDto> getLatestPostsByUser(int limit, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(0, limit, sort);
        User user = currentUserUtils.getCurrentUser();
        Page<Post> posts = postRepository.findByUser(user, pageable);
        List<PostDto> postDtos = posts.getContent().stream().map(post -> modelMapper.map(post, PostDto.class)).toList();
        return postDtos;
    }

    @Override
    public List<PostDto> getLatestPostsByCategory(Long categoryId, int limit, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(0, limit, sort);
        User user = currentUserUtils.getCurrentUser();
        Page<Post> posts = postRepository.findByCategoryIdAndUser(categoryId, pageable, user);
        List<PostDto> postDtos = posts.getContent().stream().map(post -> modelMapper.map(post, PostDto.class)).toList();
        return postDtos;
    }

    @Override
    public List<PostDto> getLatestPosts(int limit, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(0, limit, sort);
        Page<Post> posts = postRepository.findAll(pageable);
        List<PostDto> postDtos = posts.getContent().stream().map(post -> modelMapper.map(post, PostDto.class)).toList();
        return postDtos;
    }


    @Override
    public ImageDto uploadPostImage(Long postId,MultipartFile file){
       try {
            User user = currentUserUtils.getCurrentUser();
            Post post = postRepository.findByIdAndUser(postId,user);
            if(post==null) throw new ResourceNotFoundException("Post","ID",postId.toString());

            String oldImage = post.getImage();
            
            String newImage = fileService.uploadImage(imagePath, file);
            post.setImage(newImage);
            postRepository.save(post);
            
            
            if(oldImage!=null && !oldImage.isBlank()){
                Path path = Paths.get(imagePath,oldImage);
                Files.deleteIfExists(path);
            }

            ImageDto imageDto = new ImageDto();
            imageDto.setImage(newImage);

            return imageDto;
       } catch (IOException e) {
         throw new RuntimeException("Failed to update post image",e);
        }catch(Exception e){
            throw new RuntimeException("Failed to update post image",e);
        }
       
    }
}
