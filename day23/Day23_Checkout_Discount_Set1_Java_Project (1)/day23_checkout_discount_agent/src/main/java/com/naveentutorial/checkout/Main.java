package com.naveentutorial.checkout;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService();

        List<CartItem> cart = List.of(
                new CartItem("Notebook", new BigDecimal("100.00"), 2, true),
                new CartItem("Pen", new BigDecimal("20.00"), 1, false)
        );

        CheckoutResult result = checkoutService.calculateTotal(cart);

        System.out.println("Subtotal          : " + result.subtotal());
        System.out.println("Eligible quantity : " + result.eligibleItemCount());
        System.out.println("Discount applied  : " + result.discountApplied());
        System.out.println("Discount amount   : " + result.discount());
        System.out.println("Final total       : " + result.total());
    }
}
