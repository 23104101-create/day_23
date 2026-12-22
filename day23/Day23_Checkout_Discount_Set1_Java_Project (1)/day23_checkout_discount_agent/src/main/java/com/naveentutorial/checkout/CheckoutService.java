package com.naveentutorial.checkout;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

public class CheckoutService {
    private static final int MINIMUM_ELIGIBLE_QUANTITY = 2;
    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10");
    private static final int MONEY_SCALE = 2;

    public CheckoutResult calculateTotal(List<CartItem> items) {
        Objects.requireNonNull(items, "Cart items cannot be null");

        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal eligibleSubtotal = BigDecimal.ZERO;
        int eligibleItemCount = 0;

        for (CartItem item : items) {
            Objects.requireNonNull(item, "Cart cannot contain a null item");

            BigDecimal lineTotal = item.unitPrice()
                    .multiply(BigDecimal.valueOf(item.quantity()));

            subtotal = subtotal.add(lineTotal);

            if (item.discountEligible()) {
                eligibleSubtotal = eligibleSubtotal.add(lineTotal);
                eligibleItemCount += item.quantity();
            }
        }

        boolean discountApplied = eligibleItemCount >= MINIMUM_ELIGIBLE_QUANTITY;
        BigDecimal discount = discountApplied
                ? eligibleSubtotal.multiply(DISCOUNT_RATE)
                    .setScale(MONEY_SCALE, RoundingMode.HALF_UP)
                : BigDecimal.ZERO.setScale(MONEY_SCALE);

        BigDecimal total = subtotal.subtract(discount)
                .setScale(MONEY_SCALE, RoundingMode.HALF_UP);

        return new CheckoutResult(
                subtotal.setScale(MONEY_SCALE, RoundingMode.HALF_UP),
                discount,
                total,
                discountApplied,
                eligibleItemCount
        );
    }
}
