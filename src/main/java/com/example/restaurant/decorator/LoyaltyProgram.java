package com.example.restaurant.decorator;

import java.math.BigDecimal;

public interface LoyaltyProgram {
    BigDecimal apply(BigDecimal subtotal);
    String name();
}
