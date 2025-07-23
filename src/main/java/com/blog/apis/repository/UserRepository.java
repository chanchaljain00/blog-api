package com.blog.apis.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.apis.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
    Page<User> findAll(Pageable pageable);
    Optional<User> findByEmail(String email);
    Page<User> findByNameContainingIgnoreCase(String name,Pageable pageable);
    long countByRoles_Id(long roleId);
}