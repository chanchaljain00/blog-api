package com.blog.apis.service;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String uploadImage(String path,MultipartFile file) throws Exception;
    InputStream getResource(String path,String fileName) throws Exception;
}
