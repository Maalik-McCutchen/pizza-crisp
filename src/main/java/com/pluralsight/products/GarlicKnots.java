package com.pluralsight.products;

import java.math.BigDecimal;

/*
Child class of Product that represents garlic knots.
Each order of garlic knots costs $1.50.
 */

public class GarlicKnots extends Product {

    // This constructor passes the product name to the parent class.
    public GarlicKnots(String productName) {
        super(productName);
    }

    // Returns price of garlic knots.
    @Override
    public BigDecimal getProductPrice() {

        return new BigDecimal("1.50");

    }

    // Returns the product name and price for the order and receipt.
    @Override
    public String toString() {
        return getProductName() + " - $" + getProductPrice();
    }
}
