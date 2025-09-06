package com.serinsoft.product_service.service;

import com.serinsoft.product_service.dto.ProductDto;
import com.serinsoft.product_service.dto.ProductRequestDto;
import com.serinsoft.product_service.entity.Product;
import com.serinsoft.product_service.exception.IllegalStockException;
import com.serinsoft.product_service.exception.ProductNotFoundException;
import com.serinsoft.product_service.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Cacheable(cacheNames = "productById", key = "#id")
    public ProductDto get(Long id) {
        Optional<Product> product = productRepository.findById(id);

        if (product.isPresent()) {
            Product p = product.get();
            return new ProductDto(p.getId(), p.getName(), p.getPrice(), p.getStock());
        } else {
            throw new ProductNotFoundException("Product not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }


    @CacheEvict(cacheNames = "productById", key = "#id")
    @Transactional
    public ProductDto adjustStock(Long id, int delta) {
        Optional<Product> product = productRepository.findById(id);

        if (product.isPresent()) {
            Product p = product.get();
            int newStock = p.getStock() + delta;
            if (newStock < 0) {
                throw new IllegalStockException("Insufficient stock for product with id: " + id, HttpStatus.BAD_REQUEST);
            }

            p.setStock(newStock);
            productRepository.save(p);
            return new ProductDto(p.getId(), p.getName(), p.getPrice(), p.getStock());

        } else {
            throw new ProductNotFoundException("Product not found with id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    public ProductDto create(ProductRequestDto productRequest){

        Product product = Product.builder()
                .name(productRequest.name())
                .price(productRequest.price())
                .stock(productRequest.stock())
                .build();

        Product savedProduct = productRepository.save(product);

        return new ProductDto(savedProduct.getId(), savedProduct.getName(), savedProduct.getPrice(), savedProduct.getStock());

    }
}
