package com.example.service;

import com.example.model.Category;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import org.glassfish.jersey.process.internal.RequestScoped;

@RequestScoped
public class CategoryService {

    @Inject private EntityManager em;

    public List<Category> findAll(int page, int size) {
        return em.createQuery("SELECT c FROM Category c ORDER BY c.id", Category.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    public Category findById(Long id) {
        Category c = em.find(Category.class, id);
        if (c == null) throw new NotFoundException("Category not found: " + id);
        return c;
    }

    public Category create(Category c) {
        em.persist(c);
        return c;
    }

    public Category update(Long id, Category c) {
        Category existing = findById(id);
        existing.setCode(c.getCode());
        existing.setName(c.getName());
        existing.setUpdatedAt(java.time.LocalDateTime.now());
        em.merge(existing);
        return existing;
    }

    public void delete(Long id) {
        Category c = findById(id);
        em.remove(c);
    }
}