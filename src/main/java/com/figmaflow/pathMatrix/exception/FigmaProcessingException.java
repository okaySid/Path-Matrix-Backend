package com.figmaflow.pathMatrix.exception;

public class FigmaProcessingException extends RuntimeException{

    public FigmaProcessingException(String message) {
        super(message);
    }

    public FigmaProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
