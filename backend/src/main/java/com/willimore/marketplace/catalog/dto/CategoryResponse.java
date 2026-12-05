package com.willimore.marketplace.catalog.dto;

import com.willimore.marketplace.catalog.entity.Category;
import com.willimore.marketplace.catalog.entity.ProductType;

public record CategoryResponse(
        Long id,
        String name,
        String description,
        ProductType productType,
        Boolean active
) {
    public static CategoryResponse from(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getProductType(),
                category.getActive()
        );
    }
}
