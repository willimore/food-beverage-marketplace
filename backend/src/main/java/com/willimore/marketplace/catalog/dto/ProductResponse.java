package com.willimore.marketplace.catalog.dto;

import com.willimore.marketplace.catalog.entity.Product;
import com.willimore.marketplace.catalog.entity.ProductType;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        Long categoryId,
        String categoryName,
        String name,
        String description,
        ProductType productType,
        BigDecimal price,
        String imageUrl,
        Boolean active
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getCategory() != null
                        ? product.getCategory().getId() : null,
                product.getCategory() != null
                        ? product.getCategory().getName() : null,
                product.getName(),
                product.getDescription(),
                product.getProductType(),
                product.getPrice(),
                product.getImageUrl(),
                product.getActive()
        );
    }
}
