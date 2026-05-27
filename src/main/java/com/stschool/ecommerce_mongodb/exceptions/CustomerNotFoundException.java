package com.stschool.ecommerce_mongodb.exceptions;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String message) {
            super(message);
    }
    }