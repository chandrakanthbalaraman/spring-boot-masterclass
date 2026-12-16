package dev.learning.spring.phase01.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Order
 */
public record Order(
    String id,
    String name,
    String description,
    BigDecimal price,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {

}
