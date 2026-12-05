package com.willimore.marketplace.catalog.controller;

import com.willimore.marketplace.catalog.dto.CategoryResponse;
import com.willimore.marketplace.catalog.entity.ProductType;
import com.willimore.marketplace.catalog.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories(
            @RequestParam(required = false) ProductType type) {

        if (type != null) {
            return categoryService.getActiveCategoriesByType(type);
        }

        return categoryService.getAllActiveCategories();
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }
}
