package com.willimore.marketplace.catalog.repository;

import com.willimore.marketplace.catalog.entity.Category;
import com.willimore.marketplace.catalog.entity.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByActiveTrue();

    List<Category> findByProductTypeAndActiveTrue(ProductType productType);
}
