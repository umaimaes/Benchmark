package com.example.service;

import com.example.model.Item;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import org.glassfish.jersey.process.internal.RequestScoped;

@RequestScoped
public class ItemService {

    @Inject private EntityManager em;

    public List<Item> findAll(int page, int size) {
        return em.createQuery("SELECT i FROM Item i JOIN FETCH i.category ORDER BY i.id", Item.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    public List<Item> findByCategory(Long categoryId, int page, int size) {
        if (categoryId == null) throw new BadRequestException("categoryId required");
        return em.createQuery(
                        "SELECT i FROM Item i JOIN FETCH i.category WHERE i.category.id = :cid ORDER BY i.id",
                        Item.class)
                .setParameter("cid", categoryId)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    public Item findById(Long id) {
        Item i = em.find(Item.class, id);
        if (i == null) throw new NotFoundException("Item not found: " + id);
        return i;
    }

    public Item create(Item item) {
        em.persist(item);
        return item;
    }

    public Item update(Long id, Item item) {
        Item i = findById(id);
        i.setSku(item.getSku());
        i.setName(item.getName());
        i.setPrice(item.getPrice());
        i.setStock(item.getStock());
        i.setCategory(item.getCategory());
        i.setUpdatedAt(java.time.LocalDateTime.now());
        em.merge(i);
        return i;
    }

    public void delete(Long id) {
        Item i = findById(id);
        em.remove(i);
    }
}