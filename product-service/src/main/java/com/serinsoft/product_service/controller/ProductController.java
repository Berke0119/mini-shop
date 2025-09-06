package com.serinsoft.product_service.controller;

import com.serinsoft.product_service.dto.ProductDto;
import com.serinsoft.product_service.dto.ProductRequestDto;
import com.serinsoft.product_service.dto.StockDelta;
import com.serinsoft.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductRequestDto productRequest){
        ProductDto product = productService.create(productRequest);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable(name = "id") Long id){
        ProductDto product = productService.get(id);
        return ResponseEntity.ok(product);
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductDto> adjustStock(@PathVariable(name = "id") Long id, @RequestBody StockDelta stockDelta){
        ProductDto product = productService.adjustStock(id, stockDelta.delta());
        return ResponseEntity.ok(product);
    }


}
