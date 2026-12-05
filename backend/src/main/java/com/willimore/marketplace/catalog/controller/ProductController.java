
package com.willimore.marketplace.catalog.controller;

import com.willimore.marketplace.catalog.dto.ProductResponse;
import com.willimore.marketplace.catalog.entity.ProductType;
import com.willimore.marketplace.catalog.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getAllProducts(
            @RequestParam(required = false) ProductType type) {

        if (type != null) {
            return productService.getProductsByType(type);
        }

        return productService.getAllActiveProducts();
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/type/{type}")
    public List<ProductResponse> getProductsByType(
            @PathVariable ProductType type) {
        return productService.getProductsByType(type);
    }

    @GetMapping("/category/{categoryId}")
    public List<ProductResponse> getProductsByCategory(
            @PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }
}
