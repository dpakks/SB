package com.toyreview.api.exceptions;

public class ToyNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public ToyNotFoundException(String message) {
        super(message);
    }
}
