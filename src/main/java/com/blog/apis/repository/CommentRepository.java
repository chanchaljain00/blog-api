package com.blog.apis.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.apis.entity.Comment;
import com.blog.apis.entity.User;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByPostId(Long postId);
    Optional<Comment> findByIdAndUser(Long id,User user);

}
