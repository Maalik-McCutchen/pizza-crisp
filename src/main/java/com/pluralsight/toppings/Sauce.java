package com.pluralsight.toppings;

import java.math.BigDecimal;

/*
Child class of Topping that represents sauce toppings.
Uses the topping name stored in the parent class.
Sauces are included in the pizza price at no extra cost.
*/

public class Sauce extends Topping {

    // This constructor passes the sauce name to the parent class.
    public Sauce(String name) {
        super(name);
    }

    // Returns zero because sauces are free for all pizza sizes.
    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {
        return BigDecimal.ZERO;
    }

    // Returns the name of the sauce.
    @Override
    public String toString() {
        return getName();
    }
}
