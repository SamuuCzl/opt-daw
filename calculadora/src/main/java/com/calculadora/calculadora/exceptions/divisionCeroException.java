package com.calculadora.calculadora.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class divisionCeroException extends ResponseStatusException {
    public divisionCeroException(String message) {
        super(HttpStatus.BAD_REQUEST,message);
    }
}
