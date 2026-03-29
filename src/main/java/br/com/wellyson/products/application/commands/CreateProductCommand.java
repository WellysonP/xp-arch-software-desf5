package br.com.wellyson.products.application.commands;

import java.math.BigDecimal;

public record CreateProductCommand(
        String title,
        String description,
        String category,
        BigDecimal price,
        BigDecimal discountPercentage,
        String brand,
        Integer stock,
        String sku) {
}
