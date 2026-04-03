package com.example.demo.dao;

import com.example.demo.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryDao {
    List<Category> getAll();
    Category save(Category category);
    Category update(Category category);
    Optional<Category> getById(Integer id);
    void deleteById(Integer id);
}
