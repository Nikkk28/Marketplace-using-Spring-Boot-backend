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
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<?> searchProducts(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID vendorId,
            @RequestParam(defaultValue = "relevance") String sort,
            @RequestParam(required = false) String filters,
            @RequestParam(required = false) String cursor,
            @RequestParam(defaultValue = "20") int limit) {

        // Create pageable with sorting
        Sort sortBy = switch (sort) {
            case "price" -> Sort.by("title"); // TODO: Sort by price from offers
            case "rating" -> Sort.by(Sort.Direction.DESC, "rating");
            case "newest" -> Sort.by(Sort.Direction.DESC, "createdAt");
            default -> Sort.by("title"); // relevance fallback
        };

        Pageable pageable = PageRequest.of(0, limit, sortBy);
        Page<Product> products = productRepository.searchProducts(query, vendorId, pageable);

        return ResponseEntity.ok(Map.of(
                "data", products.getContent(),
                "nextCursor", products.hasNext() ? "next-page-cursor" : null,
                "total", (Object) null
        ));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> getProduct(@PathVariable UUID productId) {
        return productRepository.findById(productId)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{productId}/offers")
    public ResponseEntity<?> getProductOffers(@PathVariable UUID productId) {
        // TODO: Implement offers retrieval
        return ResponseEntity.ok(Map.of("data", "Product offers - TODO"));
    }

    @GetMapping("/{productId}/related")
    public ResponseEntity<?> getRelatedProducts(@PathVariable UUID productId) {
        // TODO: Implement related products
        return ResponseEntity.ok(Map.of("data", "Related products - TODO"));
    }
}
