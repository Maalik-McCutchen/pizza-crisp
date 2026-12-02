package com.pluralsight.toppings;

import java.math.BigDecimal;

/*
Child class of Topping that represents regular toppings.
Uses the topping name stored in the parent class.
Regular toppings are included in the pizza price at no extra cost.
*/

public class RegularTopping extends Topping {

    // This constructor passes the topping name to the parent class.
    public RegularTopping(String name) {
        super(name);
    }

    // Returns zero because regular toppings are free for all pizza sizes.
    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {
        return BigDecimal.ZERO;
    }

    // Returns the name of the regular topping.
    @Override
    public String toString() {
        return getName();
    }
}
