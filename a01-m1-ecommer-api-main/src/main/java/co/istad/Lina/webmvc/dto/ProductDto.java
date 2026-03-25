package co.istad.Lina.webmvc.dto;

import java.math.BigDecimal;

public record ProductDto(
        String name,
        BigDecimal price,
        Boolean status
) {
}
