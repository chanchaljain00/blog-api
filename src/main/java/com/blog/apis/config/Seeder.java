package com.blog.apis.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.blog.apis.entity.Role;
import com.blog.apis.repository.RoleRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class Seeder implements CommandLineRunner {
    private final RoleRepository roleRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if(roleRepository.count()==0){
            Role userRole = new Role(1L,"ROLE_USER");
            Role adminRole = new Role(2L,"ROLE_ADMIN");

            roleRepository.saveAll(List.of(userRole,adminRole));
            log.info("Default roles inserted");
        }

    }

}
