package com.example.restaurant.decorator;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public final class Money {
    private static final NumberFormat USD = NumberFormat.getCurrencyInstance(Locale.US);

    private Money() {}

    public static String fmt(BigDecimal amount) {
        return USD.format(amount);
    }
}
