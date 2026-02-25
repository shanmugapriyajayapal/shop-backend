package com.ecommerce.shop.repository;

import com.ecommerce.shop.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // No extra methods needed for basic CRUD
}
