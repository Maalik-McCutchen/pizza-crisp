package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Meat extends Topping {

    private boolean extra;

    public Meat(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {
        return null;
    }

    public boolean isExtra() {

    }

    @Override
    public String toString() {
        return "Meat{" +
                "extra=" + extra +
                '}';
    }
}
