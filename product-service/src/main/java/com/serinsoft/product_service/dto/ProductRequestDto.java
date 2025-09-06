package com.serinsoft.product_service.dto;

import java.math.BigDecimal;

public record ProductRequestDto(
        String name,
        BigDecimal price,
        Integer stock
) {
}
