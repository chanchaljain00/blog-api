package com.blog.apis.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.apis.dto.CommentDto;
import com.blog.apis.dto.CommentRequest;
import com.blog.apis.entity.Comment;
import com.blog.apis.entity.Post;
import com.blog.apis.entity.User;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.repository.CommentRepository;
import com.blog.apis.repository.PostRepository;
import com.blog.apis.service.CommentService;
import com.blog.apis.utils.CurrentUserUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommetServiceImpl implements CommentService {

    private final CurrentUserUtils currentUserUtils;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Override
    public CommentDto addComment(CommentRequest commentRequest, Long postId) {
        User user = currentUserUtils.getCurrentUser();
        Post post = postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post","Id", postId.toString()));
        Comment comment = new Comment();
        comment.setContent(commentRequest.getContent());
        comment.setUser(user);
        comment.setPost(post);
        Comment savedComment =commentRepository.save(comment);
        return  toDto(savedComment);
    }

    @Override
    public void deleteComment(Long commentId) {
        User user = currentUserUtils.getCurrentUser();
        Comment comment = commentRepository.findByIdAndUser(commentId, user).orElseThrow(()->new ResourceNotFoundException("Comment", "ID", commentId.toString()));
        commentRepository.delete(comment);
    }

    @Override
    public List<CommentDto> getCommentsByPost(Long postId) {
       List<Comment> comments = commentRepository.findByPostId(postId);
       List<CommentDto> commentDtos = comments.stream().map(this::toDto).toList();
       return commentDtos;
    }

    private CommentDto toDto(Comment comment){
        return CommentDto.builder()
        .id(comment.getId())
        .content(comment.getContent())
        .userName(comment.getUser().getName())
        .createdAt(comment.getCreatedAt())
        .build();
    }

    @Override
    public CommentDto updateComment(Long commentId, CommentRequest commentRequest) {
        User user = currentUserUtils.getCurrentUser();
        Comment comment = commentRepository.findByIdAndUser(commentId, user).orElseThrow(()->new ResourceNotFoundException("Comment","Id", commentId.toString()));
        comment.setContent(commentRequest.getContent());
        commentRepository.save(comment);
        return toDto(comment);
    }

}
