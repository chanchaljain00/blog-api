package com.blog.apis.exception;

public class BadApiRequestException extends RuntimeException {
    public BadApiRequestException(){
        super("Bad reqest from client");
    }

    public BadApiRequestException(String message){
        super(message);
    }
}
