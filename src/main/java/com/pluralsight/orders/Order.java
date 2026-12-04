package com.pluralsight.orders;

import com.pluralsight.products.Product;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
Represents the customers order.
Stores all the customers products in a list.
Calculates the order total, checks if the order is empty, and displays the details of each product in the order.
*/

public class Order {
    private List<Product> products;

    // Creates an empty list of products when a new order is created.
    public Order() {
        products = new ArrayList<>();
    }

    // Adds the selected product to the customer's order.
    public void addProduct(Product product) {
        products.add(product);
    }

    // Calculates the total price of all products in the order.
    public BigDecimal getTotal() {

        // This stream uses .map to get the price of each product.
        // Finally uses .reduce to add all the product prices together, starting at zero.
        return
        products.stream()
                .map(product -> product.getProductPrice())
                .reduce(BigDecimal.ZERO,(total, price) -> total.add(price));
    }

    // Returns true if the order has no products and false if it has products.
    public boolean isEmpty() {

        return products.isEmpty();
    }

    // Returns the details of all products in the order.
    @Override
    public String toString() {
        return products.stream()
                .map(product -> product.toString())
                .collect(Collectors.joining("\n\n"));
    }
}
