package com.serinsoft.order_service.excepitons;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class InsufficientStockException extends RuntimeException{

    private HttpStatus status;

    public InsufficientStockException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
