package com.example.restaurant.decorator;

import java.math.BigDecimal;

public class HotDog implements FoodItem {
    @Override
    public String getDescription() {
        return "Hot Dog";
    }

    @Override
    public BigDecimal getCost() {
        return new BigDecimal("4.00");
    }
}
