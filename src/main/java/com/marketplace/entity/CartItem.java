package com.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    @Column(name = "cart_id", nullable = false)
    private UUID cartId;

    @NotNull
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @NotNull
    @Column(name = "offer_id", nullable = false)
    private UUID offerId;

    @Min(1)
    @Column(nullable = false)
    private Integer quantity = 1;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "variant_selection", columnDefinition = "jsonb")
    private Map<String, Object> variantSelection;

    // Constructors
    public CartItem() {}

    public CartItem(UUID cartId, UUID productId, UUID offerId, Integer quantity) {
        this.cartId = cartId;
        this.productId = productId;
        this.offerId = offerId;
        this.quantity = quantity;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getCartId() { return cartId; }
    public void setCartId(UUID cartId) { this.cartId = cartId; }

    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }

    public UUID getOfferId() { return offerId; }
    public void setOfferId(UUID offerId) { this.offerId = offerId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Map<String, Object> getVariantSelection() { return variantSelection; }
    public void setVariantSelection(Map<String, Object> variantSelection) { this.variantSelection = variantSelection; }
}
