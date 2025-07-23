package com.blog.apis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatsResponse{
    private long totalUsers;
    private long totalPosts;
    private long totalComments;
    private long totalAdmins;
}