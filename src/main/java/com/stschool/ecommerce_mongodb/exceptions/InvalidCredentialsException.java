package com.stschool.ecommerce_mongodb.exceptions;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message)
    {
        super(message);
    }
}
