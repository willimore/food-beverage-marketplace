package com.willimore.marketplace.catalog.repository;

import com.willimore.marketplace.catalog.entity.Product;
import com.willimore.marketplace.catalog.entity.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByActiveTrue();

    List<Product> findByProductTypeAndActiveTrue(ProductType productType);

    List<Product> findByCategoryIdAndActiveTrue(Long categoryId);
}
