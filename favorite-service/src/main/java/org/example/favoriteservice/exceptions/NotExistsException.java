package org.example.favoriteservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND, reason="not exist")
public class NotExistsException extends RuntimeException {
    private String message;

    public NotExistsException(String message) {
        super();
        this.message = message;
    }
}
