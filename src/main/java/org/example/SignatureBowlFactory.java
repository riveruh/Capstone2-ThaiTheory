
package org.example;

public class SignatureBowlFactory {

    public static ThaiBowl createChickenPadThai() {

        ThaiBowl bowl = new ThaiBowl(
                "Pad Thai", "Medium", "Signature Chicken Pad Thai");

        bowl.addTopping(new Topping("Chicken", "protein", false));
        bowl.addTopping(new Topping("Bean sprouts", "regular", false));
        bowl.addTopping(new Topping("Green onions", "regular", false));

        bowl.addSauce("Tamarind sauce");
        bowl.addIncludedSide("Crushed peanuts");

        bowl.setSpiceLevel("Mild");

        return bowl;
    }

    public static ThaiBowl createBangkokFireBowl() {

        ThaiBowl bowl = new ThaiBowl(
                "Drunken Noodles", "Large", "Bangkok Fire Bowl");

        bowl.addTopping(new Topping("Beef", "protein", false));
        bowl.addTopping(new Topping("Thai basil", "regular", false));
        bowl.addTopping(new Topping("Bell peppers", "regular", false));
        bowl.addTopping(new Topping("Green onions", "regular", false));

        bowl.addSauce("Sriracha");

        bowl.setSpiceLevel("Thai hot");

        return bowl;
    }
}
