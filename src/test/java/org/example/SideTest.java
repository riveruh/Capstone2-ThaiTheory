package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SideTest {

    @Test
    public void testVegetableSpringRollPrice() {
        Side side = new Side("Vegetable spring rolls");

        assertEquals(1.50, side.getPrice(), 0.001);
    }

    @Test
    public void testChickenSpringRollPrice() {
        Side side = new Side("Chicken spring rolls");

        assertEquals(1.50, side.getPrice(), 0.001);
    }

    @Test
    public void testSideDescription() {
        Side side = new Side("Chicken spring rolls");

        assertEquals("Chicken spring rolls", side.getDescription());
    }
}