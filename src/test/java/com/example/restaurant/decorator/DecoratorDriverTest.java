package com.example.restaurant.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorDriverTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;

    @AfterEach
    void restore() {
        System.setOut(originalOut);
    }

    @Test
    void driver_runs_and_prints_key_lines() {
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));

        DecoratorDriver.main(new String[0]);

        String out = captured.toString();

        assertAll("driver output",
                () -> assertTrue(out.contains("=== Individual Items ===")),
                () -> assertTrue(out.contains("Burger + Cheese + Onions")),
                () -> assertTrue(out.contains("Fries + Ketchup")),
                () -> assertTrue(out.contains("Hot Dog + Onions + Ketchup + Cheese")),
                () -> assertTrue(out.contains("=== Order Summary ===")),
                () -> assertTrue(out.contains("Subtotal:")),
                () -> assertTrue(out.contains("Loyalty:")),
                () -> assertTrue(out.contains("Total after discount:"))
        );
    }
}
