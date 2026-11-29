package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Meat extends Topping {

    private boolean extra;

    public Meat(String name, boolean extra) {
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
                basePrice = new BigDecimal("1.00");
                extraPrice = new BigDecimal("0.50");
                break;

            case 12:
                basePrice = new BigDecimal("2.00");
                extraPrice = new BigDecimal("1.00");
                break;

            case 16:
                basePrice = new BigDecimal("3.00");
                extraPrice = new BigDecimal("1.50");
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
