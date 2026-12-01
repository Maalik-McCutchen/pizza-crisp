package com.pluralsight.toppings;

import com.pluralsight.products.Pizza;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PizzaTest {

    @Test
    public void getProductPrice_shouldReturnBasePriceForPizza () {

        // Arrange

        Pizza pizza = new Pizza("Pizza", "Thin", 8, false);

        // Act

        BigDecimal total = pizza.getProductPrice();

        // Assert

        BigDecimal expected = new BigDecimal("8.50");
        assertEquals(expected, total);
    }
}
