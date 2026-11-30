package com.pluralsight.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return getName();
    }
}
