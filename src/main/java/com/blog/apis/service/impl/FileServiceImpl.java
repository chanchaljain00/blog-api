package com.blog.apis.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.blog.apis.service.FileService;


@Service
public class FileServiceImpl implements FileService {

    @Override
    public String uploadImage(String path, MultipartFile file) throws Exception {
      String originalName = StringUtils.cleanPath(file.getOriginalFilename());
      String fileName = UUID.randomUUID().toString()+"_"+originalName;
      String filePath = path + File.separator+fileName;
      File dest = new File(path);
      if(!dest.exists()){
        dest.mkdirs();
      }

      Files.copy(file.getInputStream(),Paths.get(filePath),StandardCopyOption.REPLACE_EXISTING);
      return fileName;
    }

    @Override
    public InputStream getResource(String path, String fileName) throws Exception {
        String fullPath = path + File.separator + fileName;
        return new FileInputStream(fullPath);
    }

}
