
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SignatureBowlFactoryTest {

    @Test
    public void testChickenPadThaiPrice() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        assertEquals(9.50, bowl.getPrice(), 0.01);
    }

    @Test
    public void testBangkokFireBowlPrice() {

        ThaiBowl bowl = SignatureBowlFactory.createBangkokFireBowl();

        assertEquals(12.50, bowl.getPrice(), 0.01);
    }

    @Test
    public void testChickenPadThaiRecipe() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        assertEquals("Pad Thai", bowl.getDishType());
        assertEquals("Medium", bowl.getSize());
        assertEquals("Mild", bowl.getSpiceLevel());

        assertEquals(3, bowl.getToppings().size());
        assertTrue(bowl.getSauces().contains("Tamarind sauce"));
        assertTrue(bowl.getIncludedSides().contains("Crushed peanuts"));

        String description = bowl.getDescription();

        assertTrue(description.contains("Chicken"));
        assertTrue(description.contains("Bean sprouts"));
        assertTrue(description.contains("Green onions"));
    }

    @Test
    public void testBangkokFireBowlRecipe() {

        ThaiBowl bowl = SignatureBowlFactory.createBangkokFireBowl();

        assertEquals("Drunken Noodles", bowl.getDishType());
        assertEquals("Large", bowl.getSize());
        assertEquals("Thai hot", bowl.getSpiceLevel());

        assertEquals(4, bowl.getToppings().size());
        assertTrue(bowl.getSauces().contains("Sriracha"));

        String description = bowl.getDescription();

        assertTrue(description.contains("Beef"));
        assertTrue(description.contains("Thai basil"));
        assertTrue(description.contains("Bell peppers"));
        assertTrue(description.contains("Green onions"));
    }

    @Test
    public void testAddToppingToSignatureBowl() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        bowl.addTopping(new Topping("Fried egg", "premium", false));

        assertEquals(11.00, bowl.getPrice(), 0.01);
    }

    @Test
    public void testRemoveToppingFromSignatureBowl() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        Topping chicken = bowl.getToppings().get(0);

        bowl.removeTopping(chicken);

        assertEquals(7.50, bowl.getPrice(), 0.01);
        assertFalse(bowl.getDescription().contains("Chicken"));
    }

    @Test
    public void testSignatureBowlsAreIndependent() {

        ThaiBowl firstBowl = SignatureBowlFactory.createChickenPadThai();
        ThaiBowl secondBowl = SignatureBowlFactory.createChickenPadThai();

        firstBowl.addTopping(new Topping("Shrimp", "protein", false));

        assertEquals(11.50, firstBowl.getPrice(), 0.01);
        assertEquals(9.50, secondBowl.getPrice(), 0.01);

        assertNotSame(firstBowl, secondBowl);
    }
}
