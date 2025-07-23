package com.blog.apis.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.blog.apis.entity.User;

import lombok.extern.slf4j.Slf4j;

@Component
@RequestScope
@Slf4j
public class CurrentUserUtils {

    public User getCurrentUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    public String getCurrentUserEmail(){
        return getCurrentUser().getName();
    }

    public Long getCurrentUserId(){
        return getCurrentUser().getId();
    }

}
