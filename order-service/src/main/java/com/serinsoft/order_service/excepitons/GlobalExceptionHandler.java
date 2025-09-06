package com.serinsoft.order_service.excepitons;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleProductNotFoundException(ProductNotFoundException ex) {
        ErrorMessage errorMessage = new ErrorMessage(
                ex.getStatus().value(),
                ex.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorMessage, ex.getStatus());
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorMessage> handleProductNotFoundException(InsufficientStockException ex) {
        ErrorMessage errorMessage = new ErrorMessage(
                ex.getStatus().value(),
                ex.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorMessage, ex.getStatus());
    }

    @ExceptionHandler(UpstreamException.class)
    public ResponseEntity<ErrorMessage> handleProductNotFoundException(UpstreamException ex) {
        ErrorMessage errorMessage = new ErrorMessage(
                ex.getStatus().value(),
                ex.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorMessage, ex.getStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> handleException(Exception ex) {
        ErrorMessage errorMessage = new ErrorMessage(
                500,
                ex.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
