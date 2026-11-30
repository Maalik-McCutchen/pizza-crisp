package com.pluralsight.products;

import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza extends Product {

    private String crust;
    private int size;
    private List<Topping> toppings;
    private boolean isStuffedCrust;

    public Pizza(String productName, String crust, int size, boolean isStuffedCrust) {
        super(productName);
        this.size = size;
        this.crust = crust;
        toppings = new ArrayList<>();
        this.isStuffedCrust = isStuffedCrust;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean isStuffedCrust() {
        return isStuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        isStuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getProductPrice() {

        BigDecimal basePrice;
        BigDecimal toppingTotal;

        switch (size) {
            case 8:
                basePrice = new BigDecimal("8.50");
                break;

            case 12:
                basePrice = new BigDecimal("12.00");
                break;

            case 16:
                basePrice = new BigDecimal("16.50");
                break;

            default:
                basePrice = BigDecimal.ZERO;
        }

        toppingTotal = toppings.stream().map(topping -> topping.getToppingPrice(size))
                .reduce(BigDecimal.ZERO, (total, price) -> total.add(price));

        return basePrice.add(toppingTotal);
    }

    @Override
    public String toString() {
        return getSize() + "-inch " + getProductName() + " - $" + getProductPrice();
    }
}
