package com.sriram.ecommerce.authservice.exception;

public class UserStatusNotFoundException extends RuntimeException {
    public UserStatusNotFoundException(String status) {
        super("User status not found: " + status);
    }
}

