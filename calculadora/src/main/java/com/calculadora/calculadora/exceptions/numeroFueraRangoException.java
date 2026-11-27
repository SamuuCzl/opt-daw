package com.calculadora.calculadora.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class numeroFueraRangoException extends ResponseStatusException {
    public numeroFueraRangoException(String message) {
        super(HttpStatus.BAD_REQUEST,message);
    }
}
