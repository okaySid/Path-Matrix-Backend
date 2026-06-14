package com.figmaflow.pathMatrix.exception;


import com.figmaflow.pathMatrix.model.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception ex) {

        logger.error("Unhandled exception occurred", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        new ApiResponse(
                                "Internal Server Error",
                                null,
                                false
                        )
                );
    }

    @ExceptionHandler(FigmaProcessingException.class)
    public ResponseEntity<ApiResponse> handleFigmaException(
            FigmaProcessingException ex) {

        logger.error(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(
                        new ApiResponse(
                                ex.getMessage(),
                                null,
                                false
                        )
                );
    }

}
