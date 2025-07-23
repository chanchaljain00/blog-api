package com.blog.apis.validation;

import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ImageValidator implements ConstraintValidator<ValidImage,MultipartFile> {
    private static final long MAX_SIZE = 2*1024*1024;

    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
       if(file==null || file.isEmpty()) return false;

       String contentType = file.getContentType();
       if(contentType==null) return false;

       if(!contentType.equals(MediaType.IMAGE_JPEG_VALUE) && !contentType.equals(MediaType.IMAGE_PNG_VALUE)) return false;

       return file.getSize()<=MAX_SIZE;
    }

    
}
