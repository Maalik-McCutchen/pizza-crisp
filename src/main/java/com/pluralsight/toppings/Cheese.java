package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Cheese extends Topping {

    private boolean extra;

    public Cheese(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {
        return null;
    }

    @Override
    public String toString() {
        return null;
    }
}
