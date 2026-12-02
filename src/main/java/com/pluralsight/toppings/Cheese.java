package com.pluralsight.toppings;

import java.math.BigDecimal;

/*
Child class of Topping that represents cheese toppings.
Stores whether the customer wants extra cheese using a boolean.
Calculates the price based on the pizza size and extra cheese choice.
*/

public class Cheese extends Topping {

    private boolean extra;

    // This constructor creates a cheese topping and stores the extra cheese choice.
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

    // This method calculates the total price of the cheese topping.
    @Override
    public BigDecimal getToppingPrice(int pizzaSize) {

        BigDecimal basePrice;
        BigDecimal extraPrice;

        // Sets the regular and extra cheese prices based on the pizza size.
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

            // Sets both prices to zero if the pizza size is not valid.
            default:
                basePrice = BigDecimal.ZERO;
                extraPrice = BigDecimal.ZERO;
        }

        // Adds the extra price if the customer selected extra cheese.
        if (isExtra()) {
            basePrice = basePrice.add(extraPrice);
        }
        return basePrice;
    }

    // Returns the cheese name with "Extra" if extra cheese was selected.
    @Override
    public String toString() {

        if (isExtra()) {
            return "Extra" + " " + getName();

        } else {
             return getName();
        }
    }
}
