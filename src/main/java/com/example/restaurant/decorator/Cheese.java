package com.example.restaurant.decorator;

import java.math.BigDecimal;

public class Cheese extends ToppingDecorator {
    public Cheese(FoodItem base) {
        super(base);
    }

    @Override
    public String getDescription() {
        return base.getDescription() + " + Cheese";
    }

    @Override
    public BigDecimal getCost() {
        return base.getCost().add(new BigDecimal("0.75"));
    }
}
