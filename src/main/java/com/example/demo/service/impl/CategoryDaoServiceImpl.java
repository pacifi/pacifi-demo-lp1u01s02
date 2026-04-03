package com.example.demo.service.impl;

import com.example.demo.dao.CategoryDao;
import com.example.demo.entity.Category;
import com.example.demo.service.CategoryDaoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryDaoServiceImpl implements CategoryDaoService {

    private CategoryDao categoryDao;

    public CategoryDaoServiceImpl(CategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @Override
    public List<Category> getAll() {
        return categoryDao.getAll();
    }

    @Override
    public Category save(Category category) {
        return categoryDao.save(category);
    }

    @Override
    public Category update(Category category) {
        return categoryDao.update(category);
    }

    @Override
    public Optional<Category> getById(Integer id) {
        return categoryDao.getById(id);
    }

    @Override
    public void deleteById(Integer id) {
        categoryDao.deleteById(id);
    }

}
