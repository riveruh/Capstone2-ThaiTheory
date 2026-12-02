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
            System.out.println(RED + "[0] " + RESET + "Cancel Order");

            System.out.println(GRAY + "----------------------------------------" + RESET);
            System.out.print(GOLD + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Bowl menu otw");
                    break;

                case "2":
                    System.out.println("Drink menu otw");
                    break;

                case "3":
                    System.out.println("Spring roll menu otw");
                    break;

                case "4":
                    System.out.println("Checkout otw");
                    break;

                case "0":
                    currentOrder.clear();
                    System.out.println(RED + "Order canceled." + RESET);
                    return;

                default:
                    System.out.println(RED +
                            "Invalid option. Please try again." + RESET);
            }
        }
    }
}