package com.willimore.marketplace.catalog.service;

import com.willimore.marketplace.catalog.dto.CategoryResponse;
import com.willimore.marketplace.catalog.entity.Category;
import com.willimore.marketplace.catalog.entity.ProductType;
import com.willimore.marketplace.catalog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getAllActiveCategories() {
        return categoryRepository.findByActiveTrue()
                .stream()
                .map(CategoryResponse::from)
                .toList();
    }

    public List<CategoryResponse> getActiveCategoriesByType(ProductType productType) {
        return categoryRepository.findByProductTypeAndActiveTrue(productType)
                .stream()
                .map(CategoryResponse::from)
                .toList();
    }

    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .filter(Category::getActive)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with ID: " + id));

        return CategoryResponse.from(category);
    }
}
