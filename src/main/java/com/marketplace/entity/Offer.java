package com.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "offers", indexes = {
    @Index(name = "idx_offer_product_vendor", columnList = "product_id, vendor_id", unique = true),
    @Index(name = "idx_offer_vendor", columnList = "vendor_id"),
    @Index(name = "idx_offer_active", columnList = "active")
})
@EntityListeners(AuditingEntityListener.class)
public class Offer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @NotNull
    @Column(name = "vendor_id", nullable = false)
    private UUID vendorId;

    @Min(0)
    @Column(name = "price_amount", nullable = false)
    private Long priceAmount; // in paise

    @Column(name = "price_currency", nullable = false)
    private String priceCurrency = "INR";

    @Min(0)
    @Column(name = "list_price_amount")
    private Long listPriceAmount; // in paise

    @Min(0)
    @Column(nullable = false)
    private Integer stock = 0;

    @Column(name = "shipping_eta_days")
    private Integer shippingEtaDays = 7;

    @Column(nullable = false)
    private Boolean active = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Offer() {}

    public Offer(UUID productId, UUID vendorId, Long priceAmount, Integer stock) {
        this.productId = productId;
        this.vendorId = vendorId;
        this.priceAmount = priceAmount;
        this.stock = stock;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }

    public UUID getVendorId() { return vendorId; }
    public void setVendorId(UUID vendorId) { this.vendorId = vendorId; }

    public Long getPriceAmount() { return priceAmount; }
    public void setPriceAmount(Long priceAmount) { this.priceAmount = priceAmount; }

    public String getPriceCurrency() { return priceCurrency; }
    public void setPriceCurrency(String priceCurrency) { this.priceCurrency = priceCurrency; }

    public Long getListPriceAmount() { return listPriceAmount; }
    public void setListPriceAmount(Long listPriceAmount) { this.listPriceAmount = listPriceAmount; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getShippingEtaDays() { return shippingEtaDays; }
    public void setShippingEtaDays(Integer shippingEtaDays) { this.shippingEtaDays = shippingEtaDays; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
