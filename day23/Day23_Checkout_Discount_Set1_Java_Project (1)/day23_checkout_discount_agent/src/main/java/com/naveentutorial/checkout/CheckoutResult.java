package com.naveentutorial.checkout;

import java.math.BigDecimal;

public record CheckoutResult(
        BigDecimal subtotal,
        BigDecimal discount,
        BigDecimal total,
        boolean discountApplied,
        int eligibleItemCount
) { }
