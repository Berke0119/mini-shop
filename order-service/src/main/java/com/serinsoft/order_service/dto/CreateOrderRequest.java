package com.serinsoft.order_service.dto;

public record CreateOrderRequest(
        Long productId,
        Integer quantity
) {
}
