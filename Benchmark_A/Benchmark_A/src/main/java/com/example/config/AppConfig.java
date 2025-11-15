package com.example.config;

import com.example.Main;
import com.example.service.CategoryService;
import com.example.service.ItemService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.spi.Container;
import org.glassfish.jersey.server.spi.ContainerLifecycleListener;

public class AppConfig extends ResourceConfig {

    private final EntityManagerFactory emf;

    public AppConfig() {
        packages("com.example.resource");
        register(JacksonConfig.class);
        register(JacksonFeature.class);
        this.emf = Main.createEntityManagerFactory();

        register(new AbstractBinder() {
            @Override
            protected void configure() {
                // ✅ Instance existante → pas de .in()
                bind(emf).to(EntityManagerFactory.class);

                // Factories et classes → HK2 gère la portée via @RequestScoped
                bindFactory(EntityManagerProvider.class).to(EntityManager.class);
                bind(CategoryService.class).to(CategoryService.class);
                bind(ItemService.class).to(ItemService.class);
            }
        });

        register(new ContainerLifecycleListener() {
            @Override public void onStartup(Container c) {}
            @Override public void onReload(Container c) {}
            @Override public void onShutdown(Container c) {
                if (emf != null && emf.isOpen()) emf.close();
            }
        });
    }
}