package com.pluralsight.toppings;

import java.math.BigDecimal;

/*
Parent class for Meat, Cheese, RegularTopping, and Sauce.
Stores the topping name and allows each topping to calculate its own price.
*/

public abstract class Topping {

    private String name;

    // The constructor sets the topping name when an object is created.
    public Topping(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // This abstract method allows for each child class to calculate its own price.
    public abstract BigDecimal getToppingPrice(int pizzaSize);

    // Returns the topping name when the object is printed.
    @Override
    public String toString() {
        return name;
    }
}
