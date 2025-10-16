package com.example.restaurant.decorator;

import java.math.BigDecimal;

public abstract class ToppingDecorator implements FoodItem {
    protected final FoodItem base;

    protected ToppingDecorator(FoodItem base) {
        this.base = base;
    }

    @Override
    public String getDescription() {
        return base.getDescription(); // concrete toppings append their own text
    }

    @Override
    public BigDecimal getCost() {
        return base.getCost(); // concrete toppings add their own cost
    }
}
