package com.serinsoft.product_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ProductNotFoundException extends RuntimeException{

    private HttpStatus status;

    public ProductNotFoundException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}
