package com.blog.apis.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blog.apis.entity.Post;
import com.blog.apis.entity.User;

@Repository
public interface PostRepository extends JpaRepository<Post,Long> {
    Post findByIdAndUser(Long postId,User user);
    void deleteByIdAndUser(Long postId,User user);
    Page<Post> findByTitleContainingIgnoreCaseAndUser(String search,Pageable pageable,User user);
    Page<Post> findByCategoryIdAndUser(Long categoryId,Pageable pageable,User user);
    Page<Post> findByUser(User user,Pageable pageable);
}
