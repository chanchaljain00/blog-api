package com.blog.apis.service.impl;

import org.springframework.stereotype.Service;

import com.blog.apis.dto.StatsResponse;
import com.blog.apis.entity.Role;
import com.blog.apis.exception.ResourceNotFoundException;
import com.blog.apis.repository.CommentRepository;
import com.blog.apis.repository.PostRepository;
import com.blog.apis.repository.RoleRepository;
import com.blog.apis.repository.UserRepository;
import com.blog.apis.service.AdminService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final RoleRepository roleRepository;

    @Override
    public StatsResponse getStats() {
        long totalUsers = userRepository.count();
        long totalPosts = postRepository.count();
        long totalComments = commentRepository.count();

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
        .orElseThrow(()->new ResourceNotFoundException("Role", "name", "ROLE_ADMIN"));

        long totalAdmins = userRepository.countByRoles_Id(adminRole.getId());

        StatsResponse statsResponse = new StatsResponse(totalUsers,totalPosts,totalComments,totalAdmins);
        return statsResponse;
    }

}
