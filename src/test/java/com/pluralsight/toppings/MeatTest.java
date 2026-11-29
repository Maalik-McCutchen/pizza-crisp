package com.pluralsight.toppings;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    @Test
    public void getToppingPrice_shouldReturnOneDollarForPizza() {

        // Arrange

        Meat pepperoni = new Meat("Pepperoni", false);

        // Act

        BigDecimal actual = pepperoni.getToppingPrice(8);

        // Assert

        BigDecimal expected = new BigDecimal("1.00");
        assertEquals(expected, actual);
    }

    @Test
    public void getToppingPrice_shouldReturnThreeDollarAndExtraCents() {

        // Arrange

        Meat sausage = new Meat("Sausage", true);

        // Act

        BigDecimal actual = sausage.getToppingPrice(12);

        // Assert

        BigDecimal expected = new BigDecimal("3.00");
        assertEquals(expected, actual);
    }



}