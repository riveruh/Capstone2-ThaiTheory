package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void testEmptyOrder() {
        Order order = new Order();

        assertTrue(order.isEmpty());
        assertEquals(0.00, order.getTotal(), 0.001);
    }

    @Test
    public void testAddItem() {
        Order order = new Order();

        order.addItem(new Drink("Thai iced tea", "Medium"));

        assertEquals(1, order.getItems().size());
        assertFalse(order.isEmpty());
    }

    @Test
    public void testMixedOrderTotal() {
        Order order = new Order();

        ThaiBowl bowl = new ThaiBowl("Thai Fried Rice", "Medium");
        bowl.addTopping(new Topping("Shrimp", "protein", false));
        bowl.addTopping(new Topping("Cashews", "premium", false));

        order.addItem(bowl);
        order.addItem(new Drink("Thai iced tea", "Medium"));
        order.addItem(new Side("Vegetable spring rolls"));

        assertEquals(15.00, order.getTotal(), 0.001);
    }

    @Test
    public void testOrderWithoutBowl() {
        Order order = new Order();

        order.addItem(new Drink("Thai iced coffee", "Large"));
        order.addItem(new Side("Chicken spring rolls"));

        assertEquals(4.50, order.getTotal(), 0.001);
    }

    @Test
    public void testMultipleBowls() {
        Order order = new Order();

        ThaiBowl firstBowl = new ThaiBowl("Pad Thai", "Small");
        firstBowl.addTopping(new Topping("Tofu", "protein", false));

        ThaiBowl secondBowl = new ThaiBowl("Pad See Ew", "Medium");
        secondBowl.addTopping(new Topping("Chicken", "protein", false));

        order.addItem(firstBowl);
        order.addItem(secondBowl);

        assertEquals(14.00, order.getTotal(), 0.001);
    }

    @Test
    public void testClearOrder() {
        Order order = new Order();

        order.addItem(new Drink("Jasmine tea", "Small"));
        order.addItem(new Side("Vegetable spring rolls"));

        order.clear();

        assertTrue(order.isEmpty());
        assertEquals(0.00, order.getTotal(), 0.001);
    }

    @Test
    public void testOrderDetails() {
        Order order = new Order();

        order.addItem(new Drink("Thai iced tea", "Medium"));
        order.addItem(new Side("Chicken spring rolls"));

        String details = order.getOrderDetails();

        assertTrue(details.contains("Medium Thai iced tea"));
        assertTrue(details.contains("Chicken spring rolls"));
        assertTrue(details.contains("Total: $4.00"));
    }
}