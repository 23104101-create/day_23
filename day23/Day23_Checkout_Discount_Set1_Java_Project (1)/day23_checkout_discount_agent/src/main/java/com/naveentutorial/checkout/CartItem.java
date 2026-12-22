package com.naveentutorial.checkout;

import java.math.BigDecimal;
import java.util.Objects;

public record CartItem(
        String productName,
        BigDecimal unitPrice,
        int quantity,
        boolean discountEligible
) {
    public CartItem {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        Objects.requireNonNull(unitPrice, "Unit price is required");
        if (unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
