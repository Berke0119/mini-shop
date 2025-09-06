package com.serinsoft.order_service.config;

import com.serinsoft.order_service.client.ProductErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductFeignConfig {

    @Bean
    public ErrorDecoder errorDecoder() {
        return new ProductErrorDecoder();
    }

}
