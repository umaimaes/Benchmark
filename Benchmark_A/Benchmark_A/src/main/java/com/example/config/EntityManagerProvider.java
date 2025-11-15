package com.example.config;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.glassfish.hk2.api.Factory;
import org.glassfish.jersey.process.internal.RequestScoped;

@RequestScoped
public class EntityManagerProvider implements Factory<EntityManager> {

    private final EntityManagerFactory emf;

    @Inject
    public EntityManagerProvider(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public EntityManager provide() {
        return emf.createEntityManager();
    }

    @Override
    public void dispose(EntityManager em) {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}