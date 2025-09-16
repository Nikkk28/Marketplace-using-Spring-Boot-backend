package com.marketplace.controller;

import com.marketplace.entity.Product;
import com.marketplace.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/categories")
    public ResponseEntity<?> getCategories(@RequestParam(required = false) UUID parentId) {
        // TODO: Implement category retrieval
        return ResponseEntity.ok(Map.of("data", "Categories endpoint - TODO"));
    }
}
