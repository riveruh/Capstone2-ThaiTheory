
package org.example;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private Order currentOrder;

    // console colors
    private static final String RESET = "\u001B[0m";
    private static final String GOLD = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String GRAY = "\u001B[90m";

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    private void displayLogo() {
        System.out.println(GOLD);
        System.out.println("========================================");
        System.out.println("              )  )  )");
        System.out.println("             (  (  (");
        System.out.println("           ____________");
        System.out.println("           \\~~~~~~~~~~/");
        System.out.println("            \\________/");
        System.out.println();
        System.out.println("         T H A I  T H E O R Y");
        System.out.println("          Modern Thai Kitchen");
        System.out.println("========================================" + RESET);

        System.out.println(GREEN +
                "    Fresh ingredients. Bold flavors. A Thai Restaurant by Nicole Rivera" + RESET);
    }

    public void displayHomeScreen() {

        while (true) {
            displayLogo();

            System.out.println(GOLD + "\nMAIN MENU" + RESET);
            System.out.println(GRAY + "----------------------------------------" + RESET);

            System.out.println(GREEN + "[1] " + RESET + "New Order");
            System.out.println(RED + "[0] " + RESET + "Exit");

            System.out.println(GRAY + "----------------------------------------" + RESET);
            System.out.print(GOLD + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    currentOrder = new Order();
                    displayOrderScreen();
                    break;

                case "0":
                    System.out.println(GREEN +
                            "Thank you for visiting Thai Theory!" + RESET);
                    return;

                default:
                    System.out.println(RED +
                            "Invalid option. Please try again." + RESET);
            }
        }
    }

    private void displayOrderScreen() {

        while (true) {
            System.out.println(GOLD + "\n========================================");
            System.out.println("              THAI THEORY");
            System.out.println("               NEW ORDER");
            System.out.println("========================================" + RESET);

            if (!currentOrder.isEmpty()) {
                System.out.println(currentOrder.getOrderDetails());
            } else {
                System.out.println(GRAY +
                        "Your order is currently empty." + RESET);
            }

            System.out.println(GRAY + "----------------------------------------" + RESET);

            System.out.println(GREEN + "[1] " + RESET + "Add Thai Bowl");
            System.out.println(GREEN + "[2] " + RESET + "Add Drink");
            System.out.println(GREEN + "[3] " + RESET + "Add Spring Rolls");
            System.out.println(GREEN + "[4] " + RESET + "Checkout");
            System.out.println(GREEN + "[5] " + RESET + "Signature Bowls");
            System.out.println(RED + "[0] " + RESET + "Cancel Order");

            System.out.println(GRAY + "----------------------------------------" + RESET);
            System.out.print(GOLD + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBowl();
                    break;

                case "2":
                    addDrink();
                    break;

                case "3":
                    addSide();
                    break;

                case "4":
                    if (checkout()) {
                        return;
                    }
                    break;

                case "5":
                    addSignatureBowl();
                    break;

                case "0":
                    cancelOrder();
                    return;

                default:
                    System.out.println(RED +
                            "Invalid option. Please try again." + RESET);
            }
        }
    }

    private void addBowl() {

        System.out.println(GOLD + "\n========================================");
        System.out.println("           BUILD YOUR THAI BOWL");
        System.out.println("========================================" + RESET);

        String[] dishes = {
                "Pad Thai",
                "Pad See Ew",
                "Thai Fried Rice",
                "Drunken Noodles"
        };

        String dish = selectOption("CHOOSE YOUR DISH", dishes);

        String[] sizes = {
                "Small",
                "Medium",
                "Large"
        };

        System.out.println(GRAY + "\nBase bowl prices:");
        System.out.println("Small:  $3.50");
        System.out.println("Medium: $7.50");
        System.out.println("Large:  $9.50" + RESET);

        String size = selectOption("CHOOSE YOUR SIZE", sizes);

        ThaiBowl bowl = new ThaiBowl(dish, size);

        selectAllToppings(bowl);
        selectSauces(bowl);
        selectIncludedSides(bowl);
        selectSpiceLevel(bowl);

        addBowlToOrder(bowl);
    }

    private void addSignatureBowl() {

        ThaiBowl chickenPadThai =
                SignatureBowlFactory.createChickenPadThai();

        ThaiBowl bangkokFireBowl =
                SignatureBowlFactory.createBangkokFireBowl();

        System.out.println(GOLD + "\n========================================");
        System.out.println("             SIGNATURE BOWLS");
        System.out.println("========================================" + RESET);

        System.out.println(GREEN + "[1] " + RESET
                + chickenPadThai.getSignatureName());

        System.out.println(chickenPadThai.getDescription());
        System.out.printf(GOLD + "Starting price: $%.2f%n" + RESET,
                chickenPadThai.getPrice());

        System.out.println(GRAY + "----------------------------------------" + RESET);

        System.out.println(GREEN + "[2] " + RESET
                + bangkokFireBowl.getSignatureName());

        System.out.println(bangkokFireBowl.getDescription());
        System.out.printf(GOLD + "Starting price: $%.2f%n" + RESET,
                bangkokFireBowl.getPrice());

        System.out.println(GRAY + "----------------------------------------" + RESET);
        System.out.println(RED + "[0] " + RESET + "Go Back");

        int choice = readChoice(0, 2);

        switch (choice) {
            case 1:
                customizeSignatureBowl(chickenPadThai);
                break;

            case 2:
                customizeSignatureBowl(bangkokFireBowl);
                break;

            case 0:
                return;
        }
    }

    private void customizeSignatureBowl(ThaiBowl bowl) {

        while (true) {

            System.out.println(GOLD + "\n========================================");
            System.out.println("          CUSTOMIZE YOUR BOWL");
            System.out.println("========================================" + RESET);

            System.out.println(bowl.getDescription());

            System.out.printf(GOLD + "\nCurrent total: $%.2f%n" + RESET,
                    bowl.getPrice());

            System.out.println(GRAY + "----------------------------------------" + RESET);

            System.out.println(GREEN + "[1] " + RESET + "Add Toppings");
            System.out.println(GREEN + "[2] " + RESET + "Remove Toppings");
            System.out.println(GREEN + "[3] " + RESET + "Customize Sauces");
            System.out.println(GREEN + "[4] " + RESET + "Customize Included Sides");
            System.out.println(GREEN + "[5] " + RESET + "Change Spice Level");
            System.out.println(GREEN + "[6] " + RESET + "Add Bowl to Order");
            System.out.println(RED + "[0] " + RESET + "Cancel Bowl");

            int choice = readChoice(0, 6);

            switch (choice) {
                case 1:
                    selectAllToppings(bowl);
                    break;

                case 2:
                    removeToppings(bowl);
                    break;

                case 3:
                    customizeSauces(bowl);
                    break;

                case 4:
                    customizeIncludedSides(bowl);
                    break;

                case 5:
                    selectSpiceLevel(bowl);
                    break;

                case 6:
                    addBowlToOrder(bowl);
                    return;

                case 0:
                    System.out.println(RED + "Bowl canceled." + RESET);
                    return;
            }
        }
    }

    private void addBowlToOrder(ThaiBowl bowl) {

        currentOrder.addItem(bowl);

        System.out.println(GREEN + "\nBowl added to your order!" + RESET);
        System.out.printf(GOLD + "Bowl total: $%.2f%n" + RESET,
                bowl.getPrice());
    }

    private void selectAllToppings(ThaiBowl bowl) {

        String[] proteins = {
                "Chicken",
                "Beef",
                "Pork",
                "Shrimp",
                "Tofu",
                "Duck"
        };

        selectToppings(bowl, "CHOOSE YOUR PROTEINS",
                proteins, "protein");

        String[] premiumToppings = {
                "Fried egg",
                "Cashews",
                "Crispy wontons",
                "Bamboo shoots"
        };

        selectToppings(bowl, "CHOOSE YOUR PREMIUM TOPPINGS",
                premiumToppings, "premium");

        String[] regularToppings = {
                "Bean sprouts",
                "Green onions",
                "Carrots",
                "Thai basil",
                "Broccoli",
                "Bell peppers",
                "Cabbage",
                "Mushrooms",
                "Cilantro"
        };

        selectToppings(bowl, "CHOOSE YOUR REGULAR TOPPINGS",
                regularToppings, "regular");
    }

    private void selectSpiceLevel(ThaiBowl bowl) {

        String[] spiceLevels = {
                "No spice",
                "Mild",
                "Medium",
                "Hot",
                "Thai hot"
        };

        String spice = selectOption("CHOOSE YOUR SPICE LEVEL",
                spiceLevels);

        bowl.setSpiceLevel(spice);
    }

    private void addDrink() {

        System.out.println(GOLD + "\n========================================");
        System.out.println("               ADD A DRINK");
        System.out.println("========================================" + RESET);

        String[] sizes = {
                "Small",
                "Medium",
                "Large"
        };

        System.out.println(GRAY + "\nDrink prices:");

        for (String size : sizes) {
            Drink drink = new Drink("", size);
            System.out.printf("%s: $%.2f%n", size, drink.getPrice());
        }

        System.out.print(RESET);

        String size = selectOption("CHOOSE YOUR DRINK SIZE", sizes);

        String[] flavors = {
                "Thai iced tea",
                "Thai iced coffee",
                "Coconut water",
                "Jasmine tea"
        };

        String flavor = selectOption("CHOOSE YOUR DRINK", flavors);

        Drink drink = new Drink(flavor, size);

        currentOrder.addItem(drink);

        System.out.println(GREEN + "\nDrink added to your order!" + RESET);
        System.out.printf(GOLD + "Drink total: $%.2f%n" + RESET,
                drink.getPrice());
    }

    private void addSide() {

        System.out.println(GOLD + "\n========================================");
        System.out.println("             ADD SPRING ROLLS");
        System.out.println("========================================" + RESET);

        String[] sides = {
                "Vegetable spring rolls",
                "Chicken spring rolls"
        };

        Side exampleSide = new Side(sides[0]);

        System.out.printf(GRAY + "\nSpring rolls: $%.2f%n" + RESET,
                exampleSide.getPrice());

        String type = selectOption("CHOOSE YOUR SPRING ROLLS", sides);

        Side side = new Side(type);

        currentOrder.addItem(side);

        System.out.println(GREEN + "\nSpring rolls added to your order!" + RESET);
        System.out.printf(GOLD + "Side total: $%.2f%n" + RESET,
                side.getPrice());
    }

    private boolean checkout() {

        if (currentOrder.isEmpty()) {
            System.out.println(RED +
                    "\nYour order is empty. Please add an item before checking out."
                    + RESET);
            return false;
        }

        System.out.println(GOLD + "\n========================================");
        System.out.println("                CHECKOUT");
        System.out.println("========================================" + RESET);

        System.out.println(currentOrder.getOrderDetails());

        System.out.println(GOLD + "Would you like to confirm your order?" + RESET);
        System.out.println(GREEN + "[1] " + RESET + "Confirm Order");
        System.out.println(RED + "[0] " + RESET + "Cancel Order");

        int choice = readChoice(0, 1);

        if (choice == 0) {
            cancelOrder();
            return true;
        }

        ReceiptManager receiptManager = new ReceiptManager();

        // only complete the order if the receipt was saved
        if (!receiptManager.saveReceipt(currentOrder)) {
            System.out.println(RED +
                    "Your order could not be completed. Please try again."
                    + RESET);
            return false;
        }

        System.out.println(GREEN + "\n========================================");
        System.out.println("          ORDER CONFIRMED!");
        System.out.println("========================================" + RESET);

        System.out.printf(GOLD + "Order total: $%.2f%n" + RESET,
                currentOrder.getTotal());

        System.out.println(GREEN + "Your receipt has been saved." + RESET);
        System.out.println("Thank you for dining with Thai Theory!");

        currentOrder.clear();

        return true;
    }

    private void cancelOrder() {
        currentOrder.clear();
        System.out.println(RED + "\nOrder canceled." + RESET);
    }

    private boolean hasTopping(ThaiBowl bowl, String name,
                               String category, boolean extra) {

        for (Topping topping : bowl.getToppings()) {

            if (topping.getName().equalsIgnoreCase(name)
                    && topping.getCategory().equalsIgnoreCase(category)
                    && topping.isExtra() == extra) {

                return true;
            }
        }

        return false;
    }

    private void selectToppings(ThaiBowl bowl, String title,
                                String[] options, String category) {

        while (true) {

            System.out.println(GOLD + "\n" + title + RESET);
            System.out.println(GRAY +
                    "----------------------------------------" + RESET);

            for (int i = 0; i < options.length; i++) {

                Topping topping = new Topping(options[i], category, false);

                System.out.print(GREEN + "[" + (i + 1) + "] "
                        + RESET + options[i]);

                if (topping.getPrice(bowl.getSize()) > 0) {
                    System.out.printf(" (+$%.2f)",
                            topping.getPrice(bowl.getSize()));
                } else {
                    System.out.print(" (Included)");
                }

                if (hasTopping(bowl, options[i], category, false)) {
                    System.out.print(GRAY + " - Added" + RESET);
                }

                if (hasTopping(bowl, options[i], category, true)) {
                    System.out.print(GRAY + " + Extra" + RESET);
                }

                System.out.println();
            }

            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, options.length);

            if (choice == 0) {
                return;
            }

            String toppingName = options[choice - 1];

            boolean alreadyAdded =
                    hasTopping(bowl, toppingName, category, false);

            boolean alreadyExtra =
                    hasTopping(bowl, toppingName, category, true);

            if (alreadyAdded && alreadyExtra) {
                System.out.println(RED +
                        "You already selected this topping and its extra portion."
                        + RESET);
                continue;
            }

            if (!alreadyAdded) {
                bowl.addTopping(new Topping(toppingName, category, false));
                System.out.println(GREEN + toppingName + " added!" + RESET);
            } else {
                System.out.println(GRAY +
                        toppingName + " is already included." + RESET);
            }

            Topping extra = new Topping(toppingName, category, true);

            System.out.println(GOLD + "\nWould you like extra "
                    + toppingName.toLowerCase() + "?" + RESET);

            if (extra.getPrice(bowl.getSize()) > 0) {
                System.out.printf(GREEN + "[1] " + RESET +
                        "Yes (+$%.2f)%n", extra.getPrice(bowl.getSize()));
            } else {
                System.out.println(GREEN + "[1] " + RESET + "Yes (Free)");
            }

            System.out.println(GREEN + "[0] " + RESET + "No");

            int extraChoice = readChoice(0, 1);

            // extra portions are added separately from the original topping
            if (extraChoice == 1) {
                bowl.addTopping(extra);
                System.out.println(GREEN +
                        "Extra " + toppingName.toLowerCase() + " added!" + RESET);
            }

            System.out.printf(GOLD + "Current bowl total: $%.2f%n" + RESET,
                    bowl.getPrice());
        }
    }

    private void removeToppings(ThaiBowl bowl) {

        while (true) {

            if (bowl.getToppings().isEmpty()) {
                System.out.println(GRAY +
                        "There are no toppings to remove." + RESET);
                return;
            }

            System.out.println(GOLD + "\nREMOVE TOPPINGS" + RESET);

            for (int i = 0; i < bowl.getToppings().size(); i++) {

                Topping topping = bowl.getToppings().get(i);

                String name = topping.getName();

                if (topping.isExtra()) {
                    name = "Extra " + name;
                }

                System.out.printf(GREEN + "[%d] " + RESET +
                                "%s (-$%.2f)%n",
                        i + 1, name, topping.getPrice(bowl.getSize()));
            }

            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, bowl.getToppings().size());

            if (choice == 0) {
                return;
            }

            Topping topping = bowl.getToppings().get(choice - 1);

            // removing the original topping also removes its extra portion
            if (!topping.isExtra()) {

                for (int i = bowl.getToppings().size() - 1; i >= 0; i--) {

                    Topping selected = bowl.getToppings().get(i);

                    if (selected.isExtra()
                            && selected.getName().equalsIgnoreCase(topping.getName())
                            && selected.getCategory().equalsIgnoreCase(topping.getCategory())) {

                        bowl.removeTopping(selected);
                    }
                }
            }

            bowl.removeTopping(topping);

            System.out.println(GREEN + "Topping removed!" + RESET);

            System.out.printf(GOLD + "Current bowl total: $%.2f%n" + RESET,
                    bowl.getPrice());
        }
    }

    private void selectSauces(ThaiBowl bowl) {

        String[] sauces = {
                "Peanut sauce",
                "Sweet chili sauce",
                "Tamarind sauce",
                "Soy sauce",
                "Fish sauce",
                "Sriracha"
        };

        while (true) {

            System.out.println(GOLD + "\nCHOOSE YOUR SAUCES" + RESET);
            System.out.println(GRAY + "All sauces are included." + RESET);

            for (int i = 0; i < sauces.length; i++) {
                System.out.println(GREEN + "[" + (i + 1) + "] "
                        + RESET + sauces[i]);
            }

            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, sauces.length);

            if (choice == 0) {
                return;
            }

            String sauce = sauces[choice - 1];

            if (bowl.getSauces().contains(sauce)) {
                System.out.println(RED +
                        "You already selected this sauce." + RESET);
            } else {
                bowl.addSauce(sauce);
                System.out.println(GREEN + sauce + " added!" + RESET);
            }
        }
    }

    private void customizeSauces(ThaiBowl bowl) {

        while (true) {

            System.out.println(GOLD + "\nCUSTOMIZE SAUCES" + RESET);
            System.out.println("Current sauces: "
                    + String.join(", ", bowl.getSauces()));

            System.out.println(GREEN + "[1] " + RESET + "Add Sauces");
            System.out.println(GREEN + "[2] " + RESET + "Remove Sauce");
            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, 2);

            switch (choice) {
                case 1:
                    selectSauces(bowl);
                    break;

                case 2:
                    if (bowl.getSauces().isEmpty()) {
                        System.out.println(GRAY +
                                "There are no sauces to remove." + RESET);
                        break;
                    }

                    String[] sauces =
                            bowl.getSauces().toArray(new String[0]);

                    String sauce = selectOption("REMOVE A SAUCE", sauces);

                    bowl.removeSauce(sauce);

                    System.out.println(GREEN + sauce + " removed!" + RESET);
                    break;

                case 0:
                    return;
            }
        }
    }

    private void selectIncludedSides(ThaiBowl bowl) {

        String[] sides = {
                "Lime wedges",
                "Crushed peanuts"
        };

        while (true) {

            System.out.println(GOLD + "\nCHOOSE YOUR INCLUDED SIDES" + RESET);

            for (int i = 0; i < sides.length; i++) {
                System.out.println(GREEN + "[" + (i + 1) + "] "
                        + RESET + sides[i]);
            }

            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, sides.length);

            if (choice == 0) {
                return;
            }

            String side = sides[choice - 1];

            if (bowl.getIncludedSides().contains(side)) {
                System.out.println(RED +
                        "You already selected this side." + RESET);
            } else {
                bowl.addIncludedSide(side);
                System.out.println(GREEN + side + " added!" + RESET);
            }
        }
    }

    private void customizeIncludedSides(ThaiBowl bowl) {

        while (true) {

            System.out.println(GOLD + "\nCUSTOMIZE INCLUDED SIDES" + RESET);
            System.out.println("Current sides: "
                    + String.join(", ", bowl.getIncludedSides()));

            System.out.println(GREEN + "[1] " + RESET + "Add Included Sides");
            System.out.println(GREEN + "[2] " + RESET + "Remove Included Side");
            System.out.println(GREEN + "[0] " + RESET + "Done");

            int choice = readChoice(0, 2);

            switch (choice) {
                case 1:
                    selectIncludedSides(bowl);
                    break;

                case 2:
                    if (bowl.getIncludedSides().isEmpty()) {
                        System.out.println(GRAY +
                                "There are no included sides to remove." + RESET);
                        break;
                    }

                    String[] sides =
                            bowl.getIncludedSides().toArray(new String[0]);

                    String side = selectOption("REMOVE AN INCLUDED SIDE", sides);

                    bowl.removeIncludedSide(side);

                    System.out.println(GREEN + side + " removed!" + RESET);
                    break;

                case 0:
                    return;
            }
        }
    }

    private int readChoice(int min, int max) {

        while (true) {
            System.out.print(GOLD + "Select an option: " + RESET);

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice >= min && choice <= max) {
                    return choice;
                }

            } catch (NumberFormatException e) {
                // let the customer try again
            }

            System.out.println(RED +
                    "Invalid option. Please try again." + RESET);
        }
    }

    private String selectOption(String title, String[] options) {

        System.out.println(GOLD + "\n" + title + RESET);
        System.out.println(GRAY +
                "----------------------------------------" + RESET);

        for (int i = 0; i < options.length; i++) {
            System.out.println(GREEN + "[" + (i + 1) + "] "
                    + RESET + options[i]);
        }

        int choice = readChoice(1, options.length);

        return options[choice - 1];
    }
}
