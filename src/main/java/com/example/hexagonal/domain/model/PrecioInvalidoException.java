package com.example.hexagonal.domain.model;

public class PrecioInvalidoException extends RuntimeException {

    public PrecioInvalidoException(String message) {
        super(message);
    }
}
