package org.example.favoriteservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.BAD_REQUEST, reason="already exist")
public class AlreadyExistsException extends RuntimeException {
    private String message;

    public AlreadyExistsException(String message) {
        super();
        this.message = message;
    }
}
