package com.example.restaurant.decorator;

import java.math.BigDecimal;

public class DecoratorDriver {
    public static void main(String[] args) {
        // Build items with toppings using decorators
        FoodItem burgerWithCheeseAndOnions = new Onions(new Cheese(new Burger()));
        FoodItem friesWithKetchup = new Ketchup(new Fries());
        FoodItem loadedHotDog = new Cheese(new Ketchup(new Onions(new HotDog())));

        // Show individual items
        System.out.println("=== Individual Items ===");
        printItem(burgerWithCheeseAndOnions);
        printItem(friesWithKetchup);
        printItem(loadedHotDog);

        // Create an order
        Order order = new Order();
        order.addItem(burgerWithCheeseAndOnions);
        order.addItem(friesWithKetchup);
        order.addItem(loadedHotDog);

        System.out.println("\n=== Order Summary ===");
        order.getItems().forEach(DecoratorDriver::printItem);

        System.out.println("Subtotal: " + Money.fmt(order.getSubtotal()));

        // Apply loyalty discounts
        LoyaltyProgram loyalty = LoyaltyTier.GOLD; // try NONE, SILVER, GOLD, PLATINUM
        BigDecimal total = order.getTotalWith(loyalty);

        System.out.println("Loyalty: " + loyalty.name());
        System.out.println("Total after discount: " + Money.fmt(total));
    }

    private static void printItem(FoodItem item) {
        System.out.println("- " + item.getDescription() + " ... " + Money.fmt(item.getCost()));
    }
}
