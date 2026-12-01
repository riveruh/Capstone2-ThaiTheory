package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DrinkTest {

    @Test
    public void testSmallDrinkPrice() {
        Drink drink = new Drink("Thai iced tea", "Small");

        assertEquals(2.00, drink.getPrice(), 0.001);
    }

    @Test
    public void testMediumDrinkPrice() {
        Drink drink = new Drink("Thai iced coffee", "Medium");

        assertEquals(2.50, drink.getPrice(), 0.001);
    }

    @Test
    public void testLargeDrinkPrice() {
        Drink drink = new Drink("Coconut water", "Large");

        assertEquals(3.00, drink.getPrice(), 0.001);
    }

    @Test
    public void testDrinkDescription() {
        Drink drink = new Drink("Jasmine tea", "Medium");

        assertEquals("Medium Jasmine tea", drink.getDescription());
    }
}