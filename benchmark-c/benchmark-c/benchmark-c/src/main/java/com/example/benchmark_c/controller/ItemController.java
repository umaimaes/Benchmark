package com.example.benchmark_c.controller;

import com.example.benchmark_c.entity.Category;
import com.example.benchmark_c.entity.Item;
import com.example.benchmark_c.repository.CategoryRepository;
import com.example.benchmark_c.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    @Autowired
    private CategoryRepository categoryRepository;

    private final ItemRepository repo;
    @Value("${app.mode.join:false}") private boolean useJoin;

    @GetMapping
    public Page<Item> getAll(
            @RequestParam(required = false) Long categoryId,
            Pageable pageable) {
        if (categoryId != null) {
            return useJoin
                    ? repo.findByCategoryIdWithJoin(categoryId, pageable)
                    : repo.findByCategoryId(categoryId, pageable);
        }
        return repo.findAll(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Item> create(@Valid @RequestBody Item item) {
        Category category = categoryRepository.findById(item.getCategory().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

        item.setCategory(category);
        item.setName(item.getName().length() > 128 ? item.getName().substring(0, 128) : item.getName());

        item = repo.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> update(@PathVariable Long id, @Valid @RequestBody Item item) {
        item.setId(id);
        return ResponseEntity.ok(repo.save(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
