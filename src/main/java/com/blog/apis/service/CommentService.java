package com.blog.apis.service;

import java.util.List;

import com.blog.apis.dto.CommentDto;
import com.blog.apis.dto.CommentRequest;

public interface CommentService {
    CommentDto addComment(CommentRequest comment,Long podtId);
    void deleteComment(Long commentId);
    List<CommentDto> getCommentsByPost(Long postId);
    CommentDto updateComment(Long commentId,CommentRequest commentRequest);
}
