package com.example.benchmark_d.repository;

import com.example.benchmark_d.entity.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface ItemRepository extends JpaRepository<Item, Long> {

    Page<Item> findByCategoryId(Long categoryId, Pageable pageable);

    // Mode anti-N+1 activable via flag (non utilisé ici car Spring Data REST ne permet pas le contrôle fin)
    // Mais on peut ajouter une méthode personnalisée si besoin de comparaison
    @Query("SELECT i FROM Item i JOIN FETCH i.category WHERE i.category.id = :categoryId")
    Page<Item> findByCategoryIdWithFetch(@Param("categoryId") Long categoryId, Pageable pageable);
}