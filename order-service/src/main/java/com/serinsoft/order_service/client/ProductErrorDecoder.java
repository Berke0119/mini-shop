package com.serinsoft.order_service.client;

import com.serinsoft.order_service.excepitons.InsufficientStockException;
import com.serinsoft.order_service.excepitons.ProductNotFoundException;
import com.serinsoft.order_service.excepitons.UpstreamException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

public class ProductErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {

        int status = response.status();

        switch (status) {
            case 404:
                return new ProductNotFoundException("Product not found", HttpStatus.NOT_FOUND);

            case 409:
                return new InsufficientStockException("Insufficient stock", HttpStatus.CONFLICT);

            default:
                return new UpstreamException("Upstream service error", HttpStatus.valueOf(status));
        }

    }
}
