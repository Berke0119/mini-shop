package com.serinsoft.order_service.dto;

import com.serinsoft.order_service.entity.Order;

import java.math.BigDecimal;

public record OrderDto(
        Long id,
        Long productId,
        Integer quantity,
        BigDecimal unitPrice,
        String status,
        Long createdAt
) {

    public static OrderDto fromOrderToOrderDto(Order order){
        return new OrderDto(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

}
