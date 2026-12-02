package com.pluralsight.products;

import java.math.BigDecimal;

/*
Parent class for Pizza, Drink, and GarlicKnots.
Stores the product name and allows each product to calculate its own price.
*/

public abstract class Product {

    private String productName;

    // The constructor sets the product name when an object is created.
    public Product(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    // This abstract method allows for each child class to calculate its own price.
    public abstract BigDecimal getProductPrice();

    // Returns the product name when the object is printed.
    @Override
    public String toString() {
        return productName;
    }
}
