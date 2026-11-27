package com.calculadora.calculadora.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class numeroNegativoException extends ResponseStatusException {
    public numeroNegativoException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
