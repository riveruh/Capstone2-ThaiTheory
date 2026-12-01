package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ToppingTest {

    @Test
    public void testProteinPrices() {
        Topping topping = new Topping("Chicken", "protein", false);

        assertEquals(1.00, topping.getPrice("Small"), 0.001);
        assertEquals(2.00, topping.getPrice("Medium"), 0.001);
        assertEquals(3.00, topping.getPrice("Large"), 0.001);
    }

    @Test
    public void testExtraProteinPrices() {
        Topping topping = new Topping("Chicken", "protein", true);

        assertEquals(0.50, topping.getPrice("Small"), 0.001);
        assertEquals(1.00, topping.getPrice("Medium"), 0.001);
        assertEquals(1.50, topping.getPrice("Large"), 0.001);
    }

    @Test
    public void testPremiumPrices() {
        Topping topping = new Topping("Fried egg", "premium", false);

        assertEquals(0.75, topping.getPrice("Small"), 0.001);
        assertEquals(1.50, topping.getPrice("Medium"), 0.001);
        assertEquals(2.25, topping.getPrice("Large"), 0.001);
    }

    @Test
    public void testExtraPremiumPrices() {
        Topping topping = new Topping("Fried egg", "premium", true);

        assertEquals(0.30, topping.getPrice("Small"), 0.001);
        assertEquals(0.60, topping.getPrice("Medium"), 0.001);
        assertEquals(0.90, topping.getPrice("Large"), 0.001);
    }

    @Test
    public void testRegularToppingPrices() {
        Topping topping = new Topping("Bean sprouts", "regular", false);

        assertEquals(0.00, topping.getPrice("Small"), 0.001);
        assertEquals(0.00, topping.getPrice("Medium"), 0.001);
        assertEquals(0.00, topping.getPrice("Large"), 0.001);
    }

    @Test
    public void testExtraRegularToppingPrices() {
        Topping topping = new Topping("Bean sprouts", "regular", true);

        assertEquals(0.00, topping.getPrice("Small"), 0.001);
        assertEquals(0.00, topping.getPrice("Medium"), 0.001);
        assertEquals(0.00, topping.getPrice("Large"), 0.001);
    }
}