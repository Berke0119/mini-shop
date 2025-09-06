package com.serinsoft.order_service.client;

import com.serinsoft.order_service.config.ProductFeignConfig;
import com.serinsoft.order_service.dto.ProductDto;
import com.serinsoft.order_service.dto.StockDelta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "product-service", path = "/v1/products", configuration = ProductFeignConfig.class)
public interface ProductClient {

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable(name = "id") Long id);

    @PatchMapping("/{id}/stock")
    ProductDto adjustStock(@PathVariable(name = "id") Long id, @RequestBody StockDelta delta);

}
