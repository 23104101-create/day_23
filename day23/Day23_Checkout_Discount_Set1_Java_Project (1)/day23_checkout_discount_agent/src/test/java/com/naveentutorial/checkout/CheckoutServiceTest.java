package com.naveentutorial.checkout;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutServiceTest {
    private final CheckoutService service = new CheckoutService();

    @Test
    void appliesTenPercentWhenTwoEligibleItemsArePurchased() {
        var cart = List.of(
                new CartItem("Notebook", new BigDecimal("100.00"), 2, true)
        );

        CheckoutResult result = service.calculateTotal(cart);

        assertEquals(new BigDecimal("200.00"), result.subtotal());
        assertEquals(new BigDecimal("20.00"), result.discount());
        assertEquals(new BigDecimal("180.00"), result.total());
        assertTrue(result.discountApplied());
    }

    @Test
    void doesNotApplyDiscountWhenOnlyOneEligibleItemIsPurchased() {
        var cart = List.of(
                new CartItem("Notebook", new BigDecimal("100.00"), 1, true)
        );

        CheckoutResult result = service.calculateTotal(cart);

        assertEquals(new BigDecimal("0.00"), result.discount());
        assertEquals(new BigDecimal("100.00"), result.total());
        assertFalse(result.discountApplied());
    }

    @Test
    void discountsOnlyEligibleItems() {
        var cart = List.of(
                new CartItem("Notebook", new BigDecimal("50.00"), 2, true),
                new CartItem("Gift card", new BigDecimal("100.00"), 1, false)
        );

        CheckoutResult result = service.calculateTotal(cart);

        assertEquals(new BigDecimal("200.00"), result.subtotal());
        assertEquals(new BigDecimal("10.00"), result.discount());
        assertEquals(new BigDecimal("190.00"), result.total());
    }

    @Test
    void rejectsZeroQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new CartItem("Notebook", new BigDecimal("50.00"), 0, true));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new CartItem("Notebook", new BigDecimal("-1.00"), 1, true));
    }
}
