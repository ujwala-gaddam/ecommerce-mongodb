package com.stschool.ecommerce_mongodb.exceptions;

public class CustomerExistsException extends RuntimeException{
    public CustomerExistsException(String message){
        super(message);
    }
}
