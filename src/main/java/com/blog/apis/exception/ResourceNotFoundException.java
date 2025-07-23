package com.blog.apis.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {

    private String resorceName;
    private String fieldName;
    private String fieldValue;


    public ResourceNotFoundException(String resorceName,String fieldName,String fieldValue){
       super(String.format("%s not found with %s : %s ",resorceName,fieldName,fieldValue));
       this.resorceName=resorceName;
       this.fieldName=fieldName;
       this.fieldValue=fieldValue;
    }

}
