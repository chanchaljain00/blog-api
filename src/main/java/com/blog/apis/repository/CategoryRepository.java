package com.blog.apis.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blog.apis.entity.Category;
import com.blog.apis.entity.User;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
    Page<Category> findByTitleContainingIgnoreCaseAndUser(String search,Pageable pageable,User user);
    Category findByIdAndUser(Long id ,User user);
    void deleteByIdAndUser(Long id,User user);
    Page<Category> findByUser(Pageable pageable,User user);
}
