package com.example.restaurant.decorator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderAndLoyaltyTest {

    private Order sampleOrder() {
        // Same combo as the driver:
        // Burger + Cheese + Onions = 7.55
        // Fries + Ketchup          = 2.35
        // HotDog + Onions + Ketchup + Cheese = 5.15
        FoodItem burger = new Onions(new Cheese(new Burger()));
        FoodItem fries  = new Ketchup(new Fries());
        FoodItem hotdog = new Cheese(new Ketchup(new Onions(new HotDog())));

        Order order = new Order();
        order.addItem(burger);
        order.addItem(fries);
        order.addItem(hotdog);
        return order; // Subtotal expected: 7.55 + 2.35 + 5.15 = 15.05
    }

    @Test
    void subtotal_matches_expected_sum() {
        Order order = sampleOrder();
        assertEquals(new BigDecimal("15.05"), order.getSubtotal());
    }

    @DisplayName("Loyalty discounts are applied correctly with HALF_UP rounding to 2 decimals")
    @ParameterizedTest(name = "{0} -> expected total {1}")
    @CsvSource({
            "NONE,15.05",
            "SILVER,14.30",   // 5% of 15.05 = 0.7525 -> 0.75; total 14.30
            "GOLD,13.54",     // 10% of 15.05 = 1.505  -> 1.51; total 13.54
            "PLATINUM,12.79"  // 15% of 15.05 = 2.2575 -> 2.26; total 12.79
    })
    void loyalty_totals(LoyaltyTier tier, String expectedTotalStr) {
        Order order = sampleOrder();
        BigDecimal total = order.getTotalWith(tier);
        assertEquals(new BigDecimal(expectedTotalStr), total);
    }
}
