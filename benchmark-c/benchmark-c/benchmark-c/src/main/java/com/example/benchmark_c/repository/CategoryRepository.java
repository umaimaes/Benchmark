package com.example.benchmark_c.repository;

import com.example.benchmark_c.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

