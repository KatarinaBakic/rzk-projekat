package org.example.travelservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND, reason="not exist")
public class DestinationsNotExistsException extends RuntimeException {
    private String message;

    public DestinationsNotExistsException(String message) {
        super();
        this.message = message;
    }
}
