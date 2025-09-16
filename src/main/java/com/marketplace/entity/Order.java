package com.marketplace.entity;

import com.marketplace.common.enums.OrderStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
@EntityListeners(AuditingEntityListener.class)
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PLACED;

    @Min(0)
    @Column(name = "subtotal_amount", nullable = false)
    private Long subtotalAmount; // in paise

    @Min(0)
    @Column(name = "shipping_amount", nullable = false)
    private Long shippingAmount; // in paise

    @Min(0)
    @Column(name = "tax_amount", nullable = false)
    private Long taxAmount; // in paise

    @Min(0)
    @Column(name = "grand_total_amount", nullable = false)
    private Long grandTotalAmount; // in paise

    @Column(nullable = false)
    private String currency = "INR";

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Order() {}

    public Order(UUID userId, Long subtotalAmount, Long shippingAmount, Long taxAmount, Long grandTotalAmount) {
        this.userId = userId;
        this.subtotalAmount = subtotalAmount;
        this.shippingAmount = shippingAmount;
        this.taxAmount = taxAmount;
        this.grandTotalAmount = grandTotalAmount;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public Long getSubtotalAmount() { return subtotalAmount; }
    public void setSubtotalAmount(Long subtotalAmount) { this.subtotalAmount = subtotalAmount; }

    public Long getShippingAmount() { return shippingAmount; }
    public void setShippingAmount(Long shippingAmount) { this.shippingAmount = shippingAmount; }

    public Long getTaxAmount() { return taxAmount; }
    public void setTaxAmount(Long taxAmount) { this.taxAmount = taxAmount; }

    public Long getGrandTotalAmount() { return grandTotalAmount; }
    public void setGrandTotalAmount(Long grandTotalAmount) { this.grandTotalAmount = grandTotalAmount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
