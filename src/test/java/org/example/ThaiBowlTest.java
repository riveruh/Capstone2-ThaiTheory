package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThaiBowlTest {

    @Test
    public void testSmallBowlPrice() {
        ThaiBowl bowl = new ThaiBowl("Pad Thai", "Small");

        assertEquals(3.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testMediumBowlPrice() {
        ThaiBowl bowl = new ThaiBowl("Pad See Ew", "Medium");

        assertEquals(7.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testLargeBowlPrice() {
        ThaiBowl bowl = new ThaiBowl("Drunken Noodles", "Large");

        assertEquals(9.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testBowlWithProtein() {
        ThaiBowl bowl = new ThaiBowl("Pad See Ew", "Medium");

        bowl.addTopping(new Topping("Chicken", "protein", false));

        assertEquals(9.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testBowlWithExtraToppings() {
        ThaiBowl bowl = new ThaiBowl("Drunken Noodles", "Large");

        bowl.addTopping(new Topping("Beef", "protein", false));
        bowl.addTopping(new Topping("Beef", "protein", true));
        bowl.addTopping(new Topping("Fried egg", "premium", false));
        bowl.addTopping(new Topping("Fried egg", "premium", true));

        assertEquals(17.15, bowl.getPrice(), 0.001);
    }

    @Test
    public void testFreeCustomizations() {
        ThaiBowl bowl = new ThaiBowl("Pad Thai", "Small");

        bowl.addTopping(new Topping("Bean sprouts", "regular", false));
        bowl.addTopping(new Topping("Green onions", "regular", false));
        bowl.addSauce("Tamarind sauce");
        bowl.addIncludedSide("Lime wedges");
        bowl.setSpiceLevel("Mild");

        assertEquals(3.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testRemoveTopping() {
        ThaiBowl bowl = new ThaiBowl("Pad Thai", "Medium");
        Topping chicken = new Topping("Chicken", "protein", false);

        bowl.addTopping(chicken);
        bowl.removeTopping(chicken);

        assertEquals(7.50, bowl.getPrice(), 0.001);
    }

    @Test
    public void testBowlDescription() {
        ThaiBowl bowl = new ThaiBowl("Pad Thai", "Medium");

        bowl.addTopping(new Topping("Chicken", "protein", false));
        bowl.addTopping(new Topping("Chicken", "protein", true));
        bowl.addSauce("Tamarind sauce");
        bowl.addIncludedSide("Crushed peanuts");
        bowl.setSpiceLevel("Mild");

        String description = bowl.getDescription();

        assertTrue(description.contains("Medium Pad Thai"));
        assertTrue(description.contains("Chicken"));
        assertTrue(description.contains("Extra Chicken"));
        assertTrue(description.contains("Tamarind sauce"));
        assertTrue(description.contains("Crushed peanuts"));
        assertTrue(description.contains("Mild"));
    }
}