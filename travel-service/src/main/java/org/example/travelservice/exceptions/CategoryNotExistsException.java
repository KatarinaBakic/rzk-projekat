package org.example.travelservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND, reason="not exist")
public class CategoryNotExistsException extends RuntimeException {
    private String message;

    public CategoryNotExistsException(String message) {
        super();
        this.message = message;
    }
}