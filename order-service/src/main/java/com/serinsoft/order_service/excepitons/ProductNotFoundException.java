package com.serinsoft.order_service.excepitons;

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
