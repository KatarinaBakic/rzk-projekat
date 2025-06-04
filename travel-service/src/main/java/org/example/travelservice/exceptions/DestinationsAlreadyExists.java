package org.example.travelservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND, reason="already exist")
public class DestinationsAlreadyExists extends RuntimeException {
    private String message;

    public DestinationsAlreadyExists(String message) {
        super();
        this.message = message;
    }
}
