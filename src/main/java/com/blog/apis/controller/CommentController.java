package com.blog.apis.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.apis.dto.CommentDto;
import com.blog.apis.dto.CommentRequest;
import com.blog.apis.payload.ApiResponse;
import com.blog.apis.service.CommentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/posts/{postId}")
    public ResponseEntity<ApiResponse<CommentDto>> addComment(@Valid @RequestBody CommentRequest commentRequest,@PathVariable Long postId){
        CommentDto commentDto = commentService.addComment(commentRequest, postId);
        ApiResponse<CommentDto> response = new ApiResponse<>("Comment added successfully",true,commentDto);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    } 

    @DeleteMapping("/{commentId}")
    public ResponseEntity<ApiResponse<String>> deleteComment(@PathVariable Long commentId){
        commentService.deleteComment(commentId);
        ApiResponse<String> response = new ApiResponse<>("Comment deleted successfully",true,"Comment with Id: "+commentId+" has been deleted");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("post/{postId}")
    public ResponseEntity<ApiResponse<List<CommentDto>>> getCommentsByPost(@PathVariable Long postId){
        List<CommentDto> comments = commentService.getCommentsByPost(postId);
        ApiResponse<List<CommentDto>> response = new ApiResponse<>("Comments are fetched successfully",true,comments);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{commentId}")
    public ResponseEntity<ApiResponse<CommentDto>> updateComment(@PathVariable Long commentId,
    @Valid @RequestBody CommentRequest commentRequest){
        CommentDto commentDto = commentService.updateComment(commentId,commentRequest);
        ApiResponse<CommentDto> response = new ApiResponse<>("Comment updated succcessfully",true,commentDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
