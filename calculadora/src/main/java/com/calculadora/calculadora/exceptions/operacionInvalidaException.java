package com.calculadora.calculadora.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class operacionInvalidaException extends ResponseStatusException {
    public operacionInvalidaException(String message) {
        super(HttpStatus.BAD_REQUEST,message);
    }
}
