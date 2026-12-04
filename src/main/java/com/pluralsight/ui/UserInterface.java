package com.pluralsight.ui;

import com.pluralsight.colors.ConsoleColors;
import com.pluralsight.orders.Order;
import com.pluralsight.products.Drink;
import com.pluralsight.products.GarlicKnots;
import com.pluralsight.products.Pizza;
import com.pluralsight.receipts.ReceiptFileManager;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;
import java.util.Scanner;

/*
Handles the menus and customer input for Pizza Crisp.
Uses a Scanner to read the customers choices.
Stores the customers current order using the Order class.
Uses ReceiptFileManager to save receipts after checkout.
Allows customers to add products, customize pizzas, check out, and cancel their orders.
*/

public class UserInterface {

    private Scanner myScanner;
    private Order currentOrder;
    private ReceiptFileManager receiptFileManager;

    // This constructor creates a Scanner to read the customers input.
    public UserInterface() {
        myScanner = new Scanner(System.in);
    }

    // Displays the home screen and allows the customer to start a new order or exit.
    public void displayHomeScreen() {

        boolean running = true;

        // Keeps displaying the home screen until the customer chooses to exit.
        while (running) {
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "PIZZA CRISP" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.WHITE + "Your Pizza. Your Way. Extra Crispy." + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "MAIN MENU" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);

            System.out.println(ConsoleColors.ORANGE + "1) " + ConsoleColors.WHITE + "Start New order" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0) " + ConsoleColors.WHITE + "Exit" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Hidden Easter egg for demo day.
            if (myScanner.hasNext("potato")) {
                myScanner.nextLine();
                System.out.println(ConsoleColors.ORANGE + "\nPotato Sensei will remember this..." + ConsoleColors.RESET);
                continue;
            }

            // Checks if the customers input is not a whole number.
            // Uses .nextLine to clear the invalid input.
            // Uses continue to restart the loop and ask the customer again.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 or 0." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Uses the customers choice to decide what happens next.
            switch (choice) {

                // Creates a new order and opens the order screen.
                case 1: currentOrder = new Order();
                    displayOrderScreen();
                    break;

                // Stops the home screen loop and exits the program.
                case 0: running = false;
                    System.out.println(ConsoleColors.ORANGE + "\nThank you for visiting PIZZA CRISP!" + ConsoleColors.RESET);
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 or 0." + ConsoleColors.RESET);
            }
        }

        // Closes the Scanner when the program ends.
        myScanner.close();
    }

    // Displays the current order and allows the customer to manage their order.
    public void displayOrderScreen() {

        boolean running = true;

        // Keeps displaying the order screen until checkout or cancellation ends the order.
        while (running) {

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "ORDER SCREEN" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.ORANGE + "----- YOUR ORDER SUMMARY -----" + ConsoleColors.RESET);
            System.out.println();
            // Checks if the order is empty before displaying the order details.
            if (currentOrder.isEmpty()) {
                System.out.println("Your current order is empty.");
                System.out.println();
            } else {
                // Displays all the products and the total price.
                System.out.println(currentOrder + ConsoleColors.GREEN + "\n\nOrder Total: $" + currentOrder.getTotal() + ConsoleColors.RESET);
                System.out.println();
            }
            System.out.println(ConsoleColors.ORANGE + "ORDER MENU" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1) " + ConsoleColors.WHITE + "Add Pizza" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2) " + ConsoleColors.WHITE + "Add Drink" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3) " + ConsoleColors.WHITE + "Add Garlic Knots" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4) " + ConsoleColors.WHITE + "Checkout" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0) " + ConsoleColors.WHITE + "Cancel Order" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, or 0." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Calls the correct method based on the customers choice.
            switch (choice) {

                case 1: addPizza();
                    break;

                case 2: addDrink();
                    break;

                case 3: addGarlicKnots();
                    break;

                case 4: checkOut();

                // Returns to the home screen if the order has ended.
                if (currentOrder == null) {
                    running = false;
                }
                    break;

                case 0: cancelOrder();
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, or 0." + ConsoleColors.RESET);
            }
        }
    }

    // Allows the customer to customize a pizza and add it to their order.
    public void addPizza() {

        boolean running = true;

        String crust = "";

        // ----- Crust Selection -----

        // Keeps asking until the customer selects a valid crust.
        while (running) {
            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT CRUST" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1) " + ConsoleColors.WHITE + "Thin" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2) " + ConsoleColors.WHITE + "Regular" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3) " + ConsoleColors.WHITE + "Thick" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4) " + ConsoleColors.WHITE + "Cauliflower" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, or 4 for crust." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected crust and ends the loop.
            switch (choice) {
                case 1:
                    crust = "Thin";
                    running = false;
                    break;

                case 2:
                    crust = "Regular";
                    running = false;
                    break;

                case 3:
                    crust = "Thick";
                    running = false;
                    break;

                case 4:
                    crust = "Cauliflower";
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, or 4 for crust." + ConsoleColors.RESET);
            }
        }

        // ----- Pizza Size Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        int size = 0;

        // Keeps asking until the customer selects a valid pizza size.
        while (running) {
            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT PIZZA SIZE" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "(8-inch) - " + ConsoleColors.GREEN + "$8.50" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "(12-inch) - " + ConsoleColors.GREEN + "$12.00" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "(16-inch) - " + ConsoleColors.GREEN + "$16.50" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, or 3 for pizza size." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected pizza size and ends the loop.
            switch (choice) {
                case 1:
                    size = 8;
                    running = false;
                    break;

                case 2:
                    size = 12;
                    running = false;
                    break;

                case 3:
                    size = 16;
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, or 3 for pizza size." + ConsoleColors.RESET);
            }
        }

        // Creates a pizza using the selected crust and size.
        // Stuffed crust starts as false until the customer makes their choice.
        Pizza storePizza = new Pizza("Pizza", crust, size, false);

        // ----- Meat Topping Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        // Allows the customer to select multiple meat toppings or skip meats.
        while (running) {

            // Resets the meat name each time the menu repeats.
            String meat = "";

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT MEAT TOPPINGS" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Pepperoni" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Sausage" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Ham" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4. " + ConsoleColors.WHITE + "Bacon" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "5. " + ConsoleColors.WHITE + "Chicken" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "6. " + ConsoleColors.WHITE + "Meatball" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0. " + ConsoleColors.WHITE + "Done selecting meats" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for meat toppings or 0 to exit meats." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected meat toppings and ends the loop.
            switch (choice) {
                case 1:
                    meat = "Pepperoni";
                    break;

                case 2:
                    meat = "Sausage";
                    break;

                case 3:
                    meat = "Ham";
                    break;

                case 4:
                    meat = "Bacon";
                    break;

                case 5:
                    meat = "Chicken";
                    break;

                case 6:
                    meat = "Meatball";
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for meat toppings or 0 to exit meats." + ConsoleColors.RESET);
            }

            // Only asks about extra meat if a valid meat topping was selected.
            if (!meat.isEmpty()) {

                boolean extra = false;
                boolean userSelectExtra = true;

                // Keeps asking until the customer selects yes or no for extra meat.
                while (userSelectExtra) {

                    System.out.println();
                    System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "EXTRA MEAT" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
                    System.out.println();

                    System.out.println(ConsoleColors.WHITE + "Would you like extra " + meat + "?" + ConsoleColors.RESET);

                    System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Yes" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "No" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
                    System.out.println();

                    System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

                    // Checks for invalid input before reading the customers choice.
                    if (!myScanner.hasNextInt()) {
                        System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no extra meat" + ConsoleColors.RESET);
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();
                    myScanner.nextLine();

                    // Stores the extra meat choice using a boolean.
                    switch (extraChoice) {

                        case 1:
                            extra = true;
                            userSelectExtra = false;
                            break;

                        case 2:
                            userSelectExtra = false;
                            extra = false;
                            break;

                        default:
                            System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no extra meat" + ConsoleColors.RESET);
                    }
                }

                // Creates the meat topping and adds it to the pizza.
                Meat storeMeats = new Meat(meat, extra);
                storePizza.addTopping(storeMeats);
            }
        }

        // ----- Cheese Topping Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        // Allows the customer to select multiple cheese toppings or skip cheeses.
        while (running) {

            // Resets the cheese name each time the menu repeats.
            String cheese = "";

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT CHEESE TOPPINGS" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Mozzarella" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Parmesan" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Ricotta" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4. " + ConsoleColors.WHITE + "Goat Cheese" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "5. " + ConsoleColors.WHITE + "Feta" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0. " + ConsoleColors.WHITE + "Done selecting cheeses" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, for cheese toppings or 0 to exit cheeses." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected cheese toppings and ends the loop.
            switch (choice) {
                case 1:
                    cheese = "Mozzarella";
                    break;

                case 2:
                    cheese = "Parmesan";
                    break;

                case 3:
                    cheese = "Ricotta";
                    break;

                case 4:
                    cheese = "Goat Cheese";
                    break;

                case 5:
                    cheese = "Feta";
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, for cheese toppings or 0 to exit cheeses." + ConsoleColors.RESET);
            }

            // Only asks about extra cheese if a valid cheese topping was selected.
            if (!cheese.isEmpty()) {

                boolean extra = false;
                boolean userSelectExtra = true;

                // Keeps asking until the customer selects yes or no for extra cheese.
                while (userSelectExtra) {

                    System.out.println();
                    System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "EXTRA CHEESE" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
                    System.out.println();

                    System.out.println(ConsoleColors.WHITE + "Would you like extra " + cheese + "?" + ConsoleColors.RESET);

                    System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Yes" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "No" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
                    System.out.println();

                    System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

                    // Checks for invalid input before reading the customers choice.
                    if (!myScanner.hasNextInt()) {
                        System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no extra cheese" + ConsoleColors.RESET);
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();
                    myScanner.nextLine();

                    // Stores the extra cheese choice using a boolean.
                    switch (extraChoice) {

                        case 1:
                            extra = true;
                            userSelectExtra = false;
                            break;

                        case 2:
                            userSelectExtra = false;
                            extra = false;
                            break;

                        default:
                            System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no extra cheese" + ConsoleColors.RESET);
                    }
                }

                // Creates the cheese topping and adds it to the pizza.
                Cheese cheeses = new Cheese(cheese, extra);
                storePizza.addTopping(cheeses);
            }
        }

        // ----- Regular Topping Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        // Allows the customer to select multiple regular toppings or skip them.
        while (running) {

            String regularToppings = "";

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT REGULAR TOPPINGS" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Onions" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Mushrooms" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Bell Peppers" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4. " + ConsoleColors.WHITE + "Olives" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "5. " + ConsoleColors.WHITE + "Tomatoes" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "6. " + ConsoleColors.WHITE + "Spinach" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "7. " + ConsoleColors.WHITE + "Basil" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "8. " + ConsoleColors.WHITE + "Pineapple" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "9. " + ConsoleColors.WHITE + "Anchovies" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0. " + ConsoleColors.WHITE + "Done selecting regular toppings" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, 7, 8, 9 for regular toppings or 0 to exit regular toppings." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected regular toppings and ends the loop.
            switch (choice) {
                case 1:
                    regularToppings = "Onions";
                    break;

                case 2:
                    regularToppings = "Mushrooms";
                    break;

                case 3:
                    regularToppings = "Bell Peppers";
                    break;

                case 4:
                    regularToppings = "Olives";
                    break;

                case 5:
                    regularToppings = "Tomatoes";
                    break;

                case 6:
                    regularToppings = "Spinach";
                    break;

                case 7:
                    regularToppings = "Basil";
                    break;

                case 8:
                    regularToppings = "Pineapple";
                    break;

                case 9:
                    regularToppings = "Anchovies";
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, 7, 8, 9 for regular toppings or 0 to exit regular toppings." + ConsoleColors.RESET);
            }

            // Only creates and adds a regular topping if a valid topping was selected.
            if (!regularToppings.isEmpty()) {

                RegularTopping storeRegularToppings = new RegularTopping(regularToppings);
                storePizza.addTopping(storeRegularToppings);
            }
        }

        // ----- Sauce Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        // Allows the customer to select multiple sauces or skip sauces.
        while (running) {

            String sauce = "";

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT SAUCE TOPPINGS" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Marinara" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Alfredo" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Pesto" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4. " + ConsoleColors.WHITE + "BBQ" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "5. " + ConsoleColors.WHITE + "Buffalo" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "6. " + ConsoleColors.WHITE + "Olive Oil" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0. " + ConsoleColors.WHITE + "Done selecting sauce" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for sauce or 0 to exit sauce." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            // Stores the selected sauce toppings and ends the loop.
            int choice = myScanner.nextInt();
            myScanner.nextLine();

            switch (choice) {
                case 1:
                    sauce = "Marinara";
                    break;

                case 2:
                    sauce = "Alfredo";
                    break;

                case 3:
                    sauce = "Pesto";
                    break;

                case 4:
                    sauce = "BBQ";
                    break;

                case 5:
                    sauce = "Buffalo";
                    break;

                case 6:
                    sauce = "Olive Oil";
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for sauce or 0 to exit sauce." + ConsoleColors.RESET);
            }

            // Only creates and adds a sauce if a valid sauce was selected.
            if (!sauce.isEmpty()) {

                Sauce storeSauce = new Sauce(sauce);
                storePizza.addTopping(storeSauce);
            }
        }

        // ----- Stuffed Crust Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        // Keeps asking until the customer selects yes or no for stuffed crust.
        while (running) {

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "STUFFED CRUST" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.WHITE + "Would you like stuffed crust?" + ConsoleColors.RESET);

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Yes" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "No" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no stuffed crust." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Updates the pizzas stuffed crust choice using the setter.
            switch (choice) {
                case 1: storePizza.setStuffedCrust(true);
                    running = false;
                    break;

                case 2: storePizza.setStuffedCrust(false);
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 for yes or 2 for no stuffed crust." + ConsoleColors.RESET);
            }
        }
        // Adds the completed pizza to the customers current order.
        currentOrder.addProduct(storePizza);
    }

    // Allows the customer to select a drink size and flavor.
    public void addDrink() {

        boolean running = true;
        String size = "";

        // ----- Drink Size Selection -----

        // Keeps asking until the customer selects a valid drink size.
        while (running) {

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT DRINK SIZE" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Small - " + ConsoleColors.GREEN + "$2.00" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Medium - " + ConsoleColors.GREEN + "$2.50" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Large - " + ConsoleColors.GREEN + "$3.00" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, or 3 for drink size" + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected drink size and ends the loop.
            switch (choice) {
                case 1: size = "Small";
                    running = false;
                    break;

                case 2: size = "Medium";
                    running = false;
                    break;

                case 3: size = "Large";
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, or 3 for drink size" + ConsoleColors.RESET);
            }
        }

        // ----- Drink Flavor Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;
        String flavor = "";

        // Keeps asking until the customer selects a valid drink flavor.
        while (running) {

            System.out.println();
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "SELECT DRINK FLAVOR" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
            System.out.println();

            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Cola" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2. " + ConsoleColors.WHITE + "Lemonade" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3. " + ConsoleColors.WHITE + "Iced Tea" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4. " + ConsoleColors.WHITE + "Water" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, or 4 for drink flavor" + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Stores the selected drink flavor and ends the loop.
            switch (choice) {
                case 1: flavor = "Cola";
                    running = false;
                    break;

                case 2: flavor = "Lemonade";
                    running = false;
                    break;

                case 3: flavor = "Iced Tea";
                    running = false;
                    break;

                case 4: flavor = "Water";
                    running = false;
                    break;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1, 2, 3, or 4 for drink flavor" + ConsoleColors.RESET);
            }
        }

        // Creates the drink using the selected size and flavor.
        // Adds the drink to the customers current order.
        Drink drink = new Drink("Drink", size, flavor);
        currentOrder.addProduct(drink);
    }

    // Allows the customer to add garlic knots.
    public void addGarlicKnots() {

        // Creates garlic knots and adds it to the customers current order.
        GarlicKnots garlicKnots = new GarlicKnots("Garlic Knots");
        currentOrder.addProduct(garlicKnots);
    }

    // Displays the order details and allows the customer to confirm or cancel checkout.
    public void checkOut() {

        // Prevents the customer from checking out with an empty order.
        if (currentOrder.isEmpty()) {
            System.out.println();
            System.out.println(ConsoleColors.RED + "Your order is empty. Please add an item before checking out." + ConsoleColors.RESET);
            return;
        }

        System.out.println();
        System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.ORANGE + "CHECKOUT" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.ORANGE + "================================" + ConsoleColors.RESET);
        System.out.println();

        System.out.println(ConsoleColors.ORANGE + "----- YOUR ORDER SUMMARY -----" + ConsoleColors.RESET);
        System.out.println();

        // Displays all the products and the total price before checkout.
        System.out.println(currentOrder + ConsoleColors.GREEN + "\n\nOrder Total: $" + currentOrder.getTotal() + ConsoleColors.RESET);
        System.out.println();

        boolean running = true;

        // Keeps asking until the customer confirms or cancels checkout.
        while (running) {

            System.out.println(ConsoleColors.ORANGE + "CHECKOUT MENU" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "1. " + ConsoleColors.WHITE + "Confirm Checkout" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0. " + ConsoleColors.WHITE + "Cancel Checkout" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.GRAY + "________________________________" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 or 0." + ConsoleColors.RESET);
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();
            myScanner.nextLine();

            // Uses the customers choice to decide what happens next.
            switch (choice) {

                // Creates a ReceiptFileManager and calls saveReceipt to save the order.
                case 1: receiptFileManager = new ReceiptFileManager();
                    receiptFileManager.saveReceipt(currentOrder);
                    running = false;
                    System.out.println();
                    System.out.println(ConsoleColors.GREEN + "Your order has been successfully placed!" + ConsoleColors.RESET);
                    System.out.println(ConsoleColors.GREEN + "Thank you for choosing PIZZA CRISP!" + ConsoleColors.RESET);

                    // Sets the current order to null so the order screen can return to the home screen.
                    currentOrder = null;
                    break;

                // Cancels the current order and exits the checkout method.
                case 0: cancelOrder();
                    return;

                default:
                    System.out.println(ConsoleColors.RED + "\nInvalid selection. Please enter 1 or 0." + ConsoleColors.RESET);
            }
        }
    }

    // Allows the customer to cancel current order.
    public void cancelOrder() {

        // Sets the current order to null to clear the order after cancel.
        currentOrder = null;
        System.out.println();
        System.out.println(ConsoleColors.YELLOW + "Your order has been canceled." + ConsoleColors.RESET);
    }
}
