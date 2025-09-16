package com.marketplace.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @GetMapping("/vendors")
    public ResponseEntity<?> getVendors(@RequestParam(required = false) String status) {
        // TODO: Implement vendor listing for admin
        return ResponseEntity.ok(Map.of("message", "Admin vendors - TODO"));
    }

    @PostMapping("/vendors/{vendorId}/approve")
    public ResponseEntity<?> approveVendor(@PathVariable UUID vendorId) {
        // TODO: Implement vendor approval
        return ResponseEntity.ok(Map.of("message", "Approve vendor - TODO"));
    }

    @PostMapping("/vendors/{vendorId}/suspend")
    public ResponseEntity<?> suspendVendor(@PathVariable UUID vendorId) {
        // TODO: Implement vendor suspension
        return ResponseEntity.ok(Map.of("message", "Suspend vendor - TODO"));
    }

    @PostMapping("/products/{productId}/approve")
    public ResponseEntity<?> approveProduct(@PathVariable UUID productId) {
        // TODO: Implement product approval
        return ResponseEntity.ok(Map.of("message", "Approve product - TODO"));
    }

    @PostMapping("/products/{productId}/reject")
    public ResponseEntity<?> rejectProduct(@PathVariable UUID productId) {
        // TODO: Implement product rejection
        return ResponseEntity.ok(Map.of("message", "Reject product - TODO"));
    }

    @GetMapping("/reviews")
    public ResponseEntity<?> getPendingReviews(@RequestParam(defaultValue = "pending") String status) {
        // TODO: Implement pending reviews retrieval
        return ResponseEntity.ok(Map.of("message", "Pending reviews - TODO"));
    }

    @PostMapping("/reviews/{reviewId}/approve")
    public ResponseEntity<?> approveReview(@PathVariable UUID reviewId) {
        // TODO: Implement review approval
        return ResponseEntity.ok(Map.of("message", "Approve review - TODO"));
    }

    @PostMapping("/reviews/{reviewId}/reject")
    public ResponseEntity<?> rejectReview(@PathVariable UUID reviewId) {
        // TODO: Implement review rejection
        return ResponseEntity.ok(Map.of("message", "Reject review - TODO"));
    }
}
