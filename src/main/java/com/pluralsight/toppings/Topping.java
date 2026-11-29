package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class Topping {

    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract BigDecimal getToppingPrice(int pizzaSize);

    @Override
    public String toString() {
        return name;
    }
}
