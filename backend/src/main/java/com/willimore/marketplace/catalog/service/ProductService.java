package com.willimore.marketplace.catalog.service;

import com.willimore.marketplace.catalog.dto.ProductResponse;
import com.willimore.marketplace.catalog.entity.Product;
import com.willimore.marketplace.catalog.entity.ProductType;
import com.willimore.marketplace.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAllActiveProducts() {
        return productRepository.findByActiveTrue()
                .stream()
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .filter(Product::getActive)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with ID: " + id));

        return ProductResponse.from(product);
    }

    public List<ProductResponse> getProductsByType(ProductType productType) {
        return productRepository.findByProductTypeAndActiveTrue(productType)
                .stream()
                .map(ProductResponse::from)
                .toList();
    }

    public List<ProductResponse> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndActiveTrue(categoryId)
                .stream()
                .map(ProductResponse::from)
                .toList();
    }
}
