package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<MenuItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0.0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    public String getOrderDetails() {
        String details = "---------- ORDER DETAILS ----------\n";

        for (MenuItem item : items) {
            details += item.getDescription() + "\n";
            details += String.format("Price: $%.2f%n", item.getPrice());
            details += "\n";
        }

        details += String.format("Total: $%.2f%n", getTotal());

        return details;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}