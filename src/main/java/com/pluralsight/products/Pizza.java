package com.pluralsight.products;

import com.pluralsight.toppings.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
Child class of Product that represents a pizza.
Stores the crust, size, toppings, and stuffed crust choice.
Calculates the total price based on the size and toppings.
*/

public class Pizza extends Product {

    private String crust;
    private int size;
    private List<Topping> toppings;
    private boolean isStuffedCrust;

    // The constructor creates a pizza with an empty list of toppings.
    public Pizza(String productName, String crust, int size, boolean isStuffedCrust) {
        super(productName);
        this.size = size;
        this.crust = crust;
        toppings = new ArrayList<>();
        this.isStuffedCrust = isStuffedCrust;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isStuffedCrust() {
        return isStuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        isStuffedCrust = stuffedCrust;
    }

    // This method adds the selected topping to the pizza.
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // This method calculates the total price of the pizza.
    @Override
    public BigDecimal getProductPrice() {

        BigDecimal basePrice;
        BigDecimal toppingTotal;

        // Sets the basePrice based on the pizza size.
        switch (size) {
            case 8:
                basePrice = new BigDecimal("8.50");
                break;

            case 12:
                basePrice = new BigDecimal("12.00");
                break;

            case 16:
                basePrice = new BigDecimal("16.50");
                break;

            default:
                basePrice = BigDecimal.ZERO;
        }

        // This stream uses .map to get each topping's price based on the pizza size.
        // This stream uses .reduce to add all the topping prices together.
        toppingTotal = toppings.stream().map(topping -> topping.getToppingPrice(size))
                .reduce(BigDecimal.ZERO, (total, price) -> total.add(price));

        // Adds the basePrice and toppingTotal together.
        return basePrice.add(toppingTotal);
    }

    // Returns pizza details for the order screen, checkout, and receipt.
    @Override
    public String toString() {

        // This stream uses .filter and instanceof to find meat toppings.
        // Uses .map to convert each topping to a string.
        // Finally uses .collect to join the toppings with commas.
        String meats = toppings.stream()
                .filter(topping -> topping instanceof Meat)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        // Displays "None" if no meat toppings were selected.
        if (meats.isEmpty()) {
            meats = "None";
        }

        // This stream uses .filter and instanceof to find cheese toppings.
        // Uses .map to convert each topping to a string.
        // Finally uses .collect to join the toppings with commas.
        String cheese = toppings.stream()
                .filter(topping -> topping instanceof Cheese)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        // Displays "None" if no cheese toppings were selected.
        if (cheese.isEmpty()) {
            cheese = "None";
        }

        // This stream uses .filter and instanceof to find regular toppings.
        // Uses .map to convert each topping to a string.
        // Finally uses .collect to join the toppings with commas.
        String regularTopping = toppings.stream()
                .filter(topping -> topping instanceof RegularTopping)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        // Displays "None" if no regular toppings were selected.
        if (regularTopping.isEmpty()) {
            regularTopping = "None";
        }

        // This stream uses .filter and instanceof to find sauce toppings.
        // Uses .map to convert each topping to a string.
        // Finally uses .collect to join the toppings with commas.
        String sauce = toppings.stream()
                .filter(topping -> topping instanceof Sauce)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        // Displays "None" if no sauce toppings were selected.
        if (sauce.isEmpty()) {
            sauce = "None";
        }

        String stuffedCrust;

        // Displays Yes or No instead of true or false.
        if (isStuffedCrust) {
            stuffedCrust = "Yes";
        } else {
            stuffedCrust = "No";
        }

        // Combines all the pizza details into one string.
        return getSize() + "-inch " + getProductName() + " - $" + getProductPrice() + "\n"
                + "Crust: " + getCrust() + "\n"
                + "Meats: " + meats + "\n"
                + "Cheese: " + cheese + "\n"
                + "Regular Toppings: " + regularTopping + "\n"
                + "Sauce: " + sauce + "\n"
                + "Stuffed Crust: " + stuffedCrust;
    }
}
