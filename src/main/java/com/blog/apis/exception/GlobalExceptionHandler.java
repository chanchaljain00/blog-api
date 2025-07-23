package com.blog.apis.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import com.blog.apis.payload.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationExecption(MethodArgumentNotValidException ex){
        // ex.printStackTrace();
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->{
            errors.put(error.getField(),error.getDefaultMessage());
        });
       
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Map<Integer,String>> handleMethodValidationExecption(HandlerMethodValidationException ex){
        // ex.printStackTrace();
        Map<Integer,String> errors = new HashMap<>();
        int i = 0;
        ex.getAllErrors().forEach(error->{
            errors.put(i,error.getDefaultMessage());
        });
       
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiResponse<String>> handleMaxSizeException(MaxUploadSizeExceededException ex) {
        String message = "File size exceeds the maximum limit of 2MB.";
        ApiResponse<String> response = new ApiResponse<>(message,false,"");

        return new ResponseEntity<>(response, HttpStatus.PAYLOAD_TOO_LARGE); // 413
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleResourceNotFoundException(ResourceNotFoundException ex){
        String message = ex.getMessage();
        ApiResponse<String> response = new ApiResponse<>(message,false,"");
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<String>> handleIllegalArgumentException(IllegalArgumentException ex){
        //  ex.printStackTrace();
        ApiResponse<String> response = new ApiResponse<>(ex.getMessage(),false,"");
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGlobalException(Exception ex){
        // ex.printStackTrace();
        ApiResponse<String> response = new ApiResponse<>(ex.getMessage(),false,"");
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BadApiRequestException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadApiRequestException(BadApiRequestException ex){
        ApiResponse<Object> response = new ApiResponse<>(ex.getMessage(),false,null);
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadCredentialsException(BadCredentialsException ex){
        ApiResponse<Object> response = new ApiResponse<>("Invalid username or password",false,null);
        return new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);
    } 

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleUsernameNotFoundException(UsernameNotFoundException ex){
        ApiResponse<Object> response = new ApiResponse<>(ex.getMessage(),false,null);
        return new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
        ApiResponse<Object> response = new ApiResponse<>("Duplicate entry is not allowed",false,null);
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

}
