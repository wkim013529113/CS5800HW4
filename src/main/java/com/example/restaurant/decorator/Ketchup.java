package com.example.restaurant.decorator;

import java.math.BigDecimal;

public class Ketchup extends ToppingDecorator {
    public Ketchup(FoodItem base) {
        super(base);
    }

    @Override
    public String getDescription() {
        return base.getDescription() + " + Ketchup";
    }

    @Override
    public BigDecimal getCost() {
        return base.getCost().add(new BigDecimal("0.10"));
    }
}
