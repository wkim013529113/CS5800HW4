package com.example.restaurant.decorator;

import java.math.BigDecimal;

public class Onions extends ToppingDecorator {
    public Onions(FoodItem base) {
        super(base);
    }

    @Override
    public String getDescription() {
        return base.getDescription() + " + Onions";
    }

    @Override
    public BigDecimal getCost() {
        return base.getCost().add(new BigDecimal("0.30"));
    }
}
