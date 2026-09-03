package com.franciscotrabucco.practice.examples.order;

import java.math.BigDecimal;

public record Order(
        String id,
        BigDecimal amount
) {
}
