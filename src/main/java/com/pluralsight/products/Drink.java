package com.pluralsight.products;

import java.math.BigDecimal;

/*
Child class of Product that represents a drink.
Stores the drink size and flavor.
Calculates the price based on the drink size.
*/

public class Drink extends Product {

    private String size;
    private String flavor;

    // The constructor creates a drink with the selected size and flavor.
    public Drink(String productName, String size, String flavor) {
        super(productName);
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    // Returns the price based on the selected drink size.
    @Override
    public BigDecimal getProductPrice() {

        switch (size) {
            case "Small":
                return new BigDecimal("2.00");

            case "Medium":
                return new BigDecimal("2.50");

            case "Large":
                return new BigDecimal("3.00");

            default:
                return BigDecimal.ZERO;
        }
    }

    // Returns the drink size, flavor, and price for the order and receipt.
    @Override
    public String toString() {
        return size + " " + flavor + " - $" + getProductPrice() ;
    }
}
