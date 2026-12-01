package org.example;

public class Topping {

    private String name;
    private String category;
    private boolean extra;

    public Topping(String name, String category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }

    public double getPrice(String size) {
        double price = 0.0;

        if (category.equalsIgnoreCase("protein")) {
            switch (size.toLowerCase()) {
                case "small":
                    price = 1.00;
                    break;
                case "medium":
                    price = 2.00;
                    break;
                case "large":
                    price = 3.00;
                    break;
            }

            if (extra) {
                price = price / 2;
            }

        } else if (category.equalsIgnoreCase("premium")) {
            switch (size.toLowerCase()) {
                case "small":
                    price = 0.75;
                    break;
                case "medium":
                    price = 1.50;
                    break;
                case "large":
                    price = 2.25;
                    break;
            }

            if (extra) {
                price = price * 0.40;
            }
        }

        return price;
    }
}