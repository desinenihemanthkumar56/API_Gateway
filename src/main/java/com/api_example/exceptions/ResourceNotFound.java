package com.api_example.exceptions;

public class ResourceNotFound extends RuntimeException {
    public ResourceNotFound(String msg){
        super(msg);
    }

}
