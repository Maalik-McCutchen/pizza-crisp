package com.pluralsight.products;

import com.pluralsight.toppings.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pizza extends Product {

    private String crust;
    private int size;
    private List<Topping> toppings;
    private boolean isStuffedCrust;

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

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getProductPrice() {

        BigDecimal basePrice;
        BigDecimal toppingTotal;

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

        toppingTotal = toppings.stream().map(topping -> topping.getToppingPrice(size))
                .reduce(BigDecimal.ZERO, (total, price) -> total.add(price));

        return basePrice.add(toppingTotal);
    }

    @Override
    public String toString() {

        String meats = toppings.stream()
                .filter(topping -> topping instanceof Meat)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        if (meats.isEmpty()) {
            meats = "None";
        }

        String cheese = toppings.stream()
                .filter(topping -> topping instanceof Cheese)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        if (cheese.isEmpty()) {
            cheese = "None";
        }

        String regularTopping = toppings.stream()
                .filter(topping -> topping instanceof RegularTopping)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        if (regularTopping.isEmpty()) {
            regularTopping = "None";
        }

        String sauce = toppings.stream()
                .filter(topping -> topping instanceof Sauce)
                .map(topping -> topping.toString())
                .collect(Collectors.joining(", "));

        if (sauce.isEmpty()) {
            sauce = "None";
        }

        String stuffedCrust;

        if (isStuffedCrust) {
            stuffedCrust = "Yes";
        } else {
            stuffedCrust = "No";
        }

        return getSize() + "-inch " + getProductName() + " - $" + getProductPrice() + "\n"
                + "Crust: " + getCrust() + "\n"
                + "Meats: " + meats + "\n"
                + "Cheese: " + cheese + "\n"
                + "Regular Toppings: " + regularTopping + "\n"
                + "Sauce: " + sauce + "\n"
                + "Stuffed Crust: " + stuffedCrust;
    }
}
