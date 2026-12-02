package com.pluralsight.toppings;

import java.math.BigDecimal;

/*
Child class of Topping that represents meat toppings.
Stores whether the customer wants extra meat using a boolean.
Calculates the price based on the pizza size and extra meat choice.
*/

public class Meat extends Topping {

    private boolean extra;

    // This constructor creates a meat topping and stores the extra meat choice.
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

    // This method calculates the total price of the meat topping.
    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {

        BigDecimal basePrice;
        BigDecimal extraPrice;

        // Sets the regular and extra meat prices based on the pizza size.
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

            // Sets both prices to zero if the pizza size is not valid.
            default:
                basePrice = BigDecimal.ZERO;
                extraPrice = BigDecimal.ZERO;
        }

        // Adds the extra price if the user selected extra meat.
        if (isExtra()) {
            basePrice = basePrice.add(extraPrice);
        }
        return basePrice;
    }

    // Returns the meat name with "Extra" if extra meat was selected.
    @Override
    public String toString() {

        if (isExtra()) {
            return "Extra" + " " + getName();
        } else {

            return getName();
        }
    }
}
