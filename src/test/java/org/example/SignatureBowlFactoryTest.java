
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

        assertTrue(description.contains("- Chicken"));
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
        assertFalse(bowl.getToppings().contains(chicken));
        assertFalse(bowl.getDescription().contains("- Chicken"));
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

    @Test
    public void testSignatureNames() {

        ThaiBowl chickenPadThai =
                SignatureBowlFactory.createChickenPadThai();

        ThaiBowl bangkokFireBowl =
                SignatureBowlFactory.createBangkokFireBowl();

        assertEquals("Signature Chicken Pad Thai",
                chickenPadThai.getSignatureName());

        assertEquals("Bangkok Fire Bowl",
                bangkokFireBowl.getSignatureName());

        assertTrue(chickenPadThai.getDescription()
                .contains("Signature Chicken Pad Thai"));

        assertTrue(bangkokFireBowl.getDescription()
                .contains("Bangkok Fire Bowl"));
    }

    @Test
    public void testCustomizeSauces() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        bowl.removeSauce("Tamarind sauce");
        bowl.addSauce("Peanut sauce");

        assertFalse(bowl.getSauces().contains("Tamarind sauce"));
        assertTrue(bowl.getSauces().contains("Peanut sauce"));

        assertEquals(9.50, bowl.getPrice(), 0.01);
    }

    @Test
    public void testCustomizeIncludedSides() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        bowl.removeIncludedSide("Crushed peanuts");
        bowl.addIncludedSide("Lime wedges");

        assertFalse(bowl.getIncludedSides().contains("Crushed peanuts"));
        assertTrue(bowl.getIncludedSides().contains("Lime wedges"));

        assertEquals(9.50, bowl.getPrice(), 0.01);
    }

    @Test
    public void testCustomizeSpiceLevel() {

        ThaiBowl bowl = SignatureBowlFactory.createBangkokFireBowl();

        bowl.setSpiceLevel("Mild");

        assertEquals("Mild", bowl.getSpiceLevel());
        assertEquals(12.50, bowl.getPrice(), 0.01);
    }

    @Test
    public void testCustomizedSignatureBowlInOrder() {

        ThaiBowl bowl = SignatureBowlFactory.createChickenPadThai();

        bowl.addTopping(new Topping("Fried egg", "premium", false));

        Order order = new Order();

        order.addItem(bowl);
        order.addItem(new Drink("Thai iced tea", "Medium"));
        order.addItem(new Side("Vegetable spring rolls"));

        assertEquals(15.00, order.getTotal(), 0.01);

        String details = order.getOrderDetails();

        assertTrue(details.contains("Signature Chicken Pad Thai"));
        assertTrue(details.contains("Fried egg"));
        assertTrue(details.contains("Total: $15.00"));
    }
}
