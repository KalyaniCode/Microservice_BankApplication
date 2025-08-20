package com.kalyanicodes.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String fieldName, String fieldValue, String Resource) {
        super(String.format("%s not found with %s : '%s'", Resource, fieldName, fieldValue));
    }

}
