package com.example.restaurant.decorator;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum LoyaltyTier implements LoyaltyProgram {
    NONE(0),
    SILVER(5),
    GOLD(10),
    PLATINUM(15);

    private final int percent;

    LoyaltyTier(int percent) {
        this.percent = percent;
    }

    @Override
    public BigDecimal apply(BigDecimal subtotal) {
        BigDecimal discount = subtotal
                .multiply(BigDecimal.valueOf(percent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return subtotal.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }
}
