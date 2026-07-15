package com.example.user.service.UserService.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(){
        super("with this id user not found");
    }
    public  ResourceNotFoundException(String message){
        super(message);
    }
}
