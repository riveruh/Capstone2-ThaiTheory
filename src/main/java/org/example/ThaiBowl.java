
package org.example;

import java.util.ArrayList;
import java.util.List;

public class ThaiBowl extends MenuItem {

    private String dishType;
    private String size;
    private String signatureName;
    private String spiceLevel;
    private List<Topping> toppings;
    private List<String> sauces;
    private List<String> includedSides;

    public ThaiBowl(String dishType, String size) {
        this(dishType, size, "");
    }

    public ThaiBowl(String dishType, String size, String signatureName) {
        this.dishType = dishType;
        this.size = size;
        this.signatureName = signatureName;
        this.spiceLevel = "No spice";
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.includedSides = new ArrayList<>();
    }

    public String getDishType() {
        return dishType;
    }

    public String getSize() {
        return size;
    }

    public String getSignatureName() {
        return signatureName;
    }

    public String getSpiceLevel() {
        return spiceLevel;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public List<String> getSauces() {
        return sauces;
    }

    public List<String> getIncludedSides() {
        return includedSides;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    public void removeSauce(String sauce) {
        sauces.remove(sauce);
    }

    public void addIncludedSide(String side) {
        includedSides.add(side);
    }

    public void removeIncludedSide(String side) {
        includedSides.remove(side);
    }

    public void setSpiceLevel(String level) {
        this.spiceLevel = level;
    }

    @Override
    public double getPrice() {
        double price = 0.0;

        switch (size.toLowerCase()) {
            case "small":
                price = 3.50;
                break;
            case "medium":
                price = 7.50;
                break;
            case "large":
                price = 9.50;
                break;
        }

        // add the cost of each selected topping
        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }

        return price;
    }

    @Override
    public String getDescription() {

        String description = size + " " + dishType;

        if (!signatureName.isEmpty()) {
            description = size + " " + signatureName
                    + " (" + dishType + ")";
        }

        description += "\n  Spice level: " + spiceLevel;

        if (!toppings.isEmpty()) {
            description += "\n  Toppings:";

            for (Topping topping : toppings) {
                description += "\n    - ";

                if (topping.isExtra()) {
                    description += "Extra ";
                }

                description += topping.getName();
            }
        }

        if (!sauces.isEmpty()) {
            description += "\n  Sauces: "
                    + String.join(", ", sauces);
        }

        if (!includedSides.isEmpty()) {
            description += "\n  Included sides: "
                    + String.join(", ", includedSides);
        }

        return description;
    }
}
