package org.example;

public class Side extends MenuItem {

    private String type;

    public Side(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return type;
    }
}