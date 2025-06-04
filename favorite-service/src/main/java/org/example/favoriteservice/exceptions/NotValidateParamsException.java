package org.example.favoriteservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND, reason="not valid request")
public class NotValidateParamsException extends RuntimeException {

    private String message;

    public NotValidateParamsException(String message) {
        super();
        this.message = message;
    }
}
