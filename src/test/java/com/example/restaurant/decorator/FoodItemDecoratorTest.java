package com.example.restaurant.decorator;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemDecoratorTest {

    @Test
    void burger_withCheeseAndOnions_costAndDescription() {
        FoodItem item = new Onions(new Cheese(new Burger()));

        assertEquals("Burger + Cheese + Onions", item.getDescription());
        assertEquals(new BigDecimal("7.55"), item.getCost()); // 6.50 + 0.75 + 0.30
    }

    @Test
    void fries_withKetchup_costAndDescription() {
        FoodItem item = new Ketchup(new Fries());

        assertEquals("Fries + Ketchup", item.getDescription());
        assertEquals(new BigDecimal("2.35"), item.getCost()); // 2.25 + 0.10
    }

    @Test
    void hotDog_loaded_costAndDescription() {
        FoodItem item = new Cheese(new Ketchup(new Onions(new HotDog())));

        assertEquals("Hot Dog + Onions + Ketchup + Cheese", item.getDescription());
        assertEquals(new BigDecimal("5.15"), item.getCost()); // 4.00 + 0.30 + 0.10 + 0.75
    }
}
