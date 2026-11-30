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

        BigDecimal basePrice;
        BigDecimal extraPrice;

        switch (pizzaSize) {

            case 8:
                basePrice = new BigDecimal("0.75");
                extraPrice = new BigDecimal("0.30");
                break;

            case 12:
                basePrice = new BigDecimal("1.50");
                extraPrice = new BigDecimal("0.60");
                break;

            case 16:
                basePrice = new BigDecimal("2.25");
                extraPrice = new BigDecimal("0.90");
                break;

            default:
                basePrice = BigDecimal.ZERO;
                extraPrice = BigDecimal.ZERO;
        }

        if (isExtra()) {
            basePrice = basePrice.add(extraPrice);
        }
        return basePrice;
    }

    @Override
    public String toString() {

        if (isExtra()) {
            return "Extra" + " " + getName();

        } else {
             return getName();
        }
    }
}
