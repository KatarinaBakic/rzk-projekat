package org.example.travelservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.BAD_REQUEST, reason="category already exist")
public class CategoryAlreadyExists extends RuntimeException {
    private String message;

    public CategoryAlreadyExists(String message) {
        super();
        this.message = message;
    }
}
