package com.example.demo.dao.impl;

import com.example.demo.dao.CategoryDao;
import com.example.demo.entity.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class CategoryDaoImpl implements CategoryDao {

    @PersistenceContext
    private EntityManager entityManager;

    /*

        @Override
        public List<Category> getAll() {
            return entityManager
                    .createNativeQuery("SELECT * FROM category", Category.class)
                    .getResultList();
        }
     */

    @Override
    public List<Category> getAll() {
        List<Object[]> rows = entityManager
                .createNativeQuery("SELECT * FROM category")
                .getResultList();

        List<Category> categories = new ArrayList<>();
        for (Object[] row : rows) {
            Category category = new Category();
            category.setId((Integer) row[0]);
            category.setName((String) row[1]);
            categories.add(category);
        }
        return categories;
    }

    public Category saveMysql(Category category) {
        entityManager
                .createNativeQuery("INSERT INTO category(name) VALUES(?)")
                .setParameter(1, category.getName())
                .executeUpdate();

        Category saved = (Category) entityManager
                .createNativeQuery("SELECT * FROM category WHERE id = LAST_INSERT_ID()", Category.class)
                .getSingleResult();

        return saved;
    }

    @Override
    public Category save(Category category) {
        // Save postgres RETURNING
        Integer generatedId = (Integer) entityManager
                .createNativeQuery("INSERT INTO category(name) VALUES(?) RETURNING id")
                .setParameter(1, category.getName())
                .getSingleResult();

        /*
        return (Category) entityManager
                .createNativeQuery("SELECT * FROM category WHERE id = ?", Category.class)
                .setParameter(1, generatedId)
                .getSingleResult();

         */
        Object[] row = (Object[]) entityManager
                .createNativeQuery("SELECT * FROM category WHERE id = ?")
                .setParameter(1, generatedId)
                .getSingleResult();

        Category saved = new Category();
        saved.setId((Integer) row[0]);
        saved.setName((String) row[1]);
        return saved;
    }

    @Override
    public Category update(Category category) {
        entityManager
                .createNativeQuery("UPDATE category SET name = ? WHERE id = ?")
                .setParameter(1, category.getName())
                .setParameter(2, category.getId())
                .executeUpdate();

        return (Category) entityManager
                .createNativeQuery("SELECT * FROM category WHERE id = ?", Category.class)
                .setParameter(1, category.getId())
                .getSingleResult();
    }

    @Override
    public Optional<Category> getById(Integer id) {
        List<Category> result = entityManager
                .createNativeQuery("SELECT * FROM category WHERE id = ?", Category.class)
                .setParameter(1, id)
                .getResultList();

        if (result.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(result.get(0));
    }

    @Override
    public void deleteById(Integer id) {
        entityManager
                .createNativeQuery("DELETE FROM category WHERE id = ?")
                .setParameter(1, id)
                .executeUpdate();
    }
}
