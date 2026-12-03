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
Handles the menus and customer input for pizza licious.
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

            // Checks if the customers input is not a whole number.
            // Uses .nextLine to clear the invalid input.
            // Uses continue to restart the loop and ask the customer again.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            // Uses the customers choice to decide what happens next.
            switch (choice) {

                // Creates a new order and opens the order screen.
                case 1: currentOrder = new Order();
                    displayOrderScreen();
                    break;

                // Stops the home screen loop and exits the program.
                case 0: running = false;
                    System.out.println("\nThank you for visiting PIZZA-LICIOUS!");
                    break;

                default:
                    System.out.println("\nInvalid selection. Please enter 1 or 0.");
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

            // Checks if the order is empty before displaying the order details.
            if (currentOrder.isEmpty()) {
                System.out.println("Your current order is empty.");
                System.out.println();
            } else {
                // Displays all the products and the total price.
                System.out.println(currentOrder + "\n\nOrder Total: $" + currentOrder.getTotal());
                System.out.println();
            }

            System.out.println(ConsoleColors.ORANGE + "1) " + ConsoleColors.WHITE + "Add Pizza" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "2) " + ConsoleColors.WHITE + "Add Drink" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "3) " + ConsoleColors.WHITE + "Add Garlic Knots" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "4) " + ConsoleColors.WHITE + "Checkout" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.ORANGE + "0) " + ConsoleColors.WHITE + "Cancel Order" + ConsoleColors.RESET);
            System.out.println();

            System.out.print(ConsoleColors.YELLOW + "Enter your choice: " + ConsoleColors.RESET);

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, or 0.");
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
            System.out.println("===== SELECT CRUST =====");
            System.out.println();

            System.out.println("1. Thin");
            System.out.println("2. Regular");
            System.out.println("3. Thick");
            System.out.println("4. Cauliflower");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for crust.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for crust.");
            }
        }

        // ----- Pizza Size Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;

        int size = 0;

        // Keeps asking until the customer selects a valid pizza size.
        while (running) {
            System.out.println();
            System.out.println("===== SELECT PIZZA SIZE =====");
            System.out.println();

            System.out.println("1. (8-inch) - $8.50");
            System.out.println("2. (12-inch) - $12.00");
            System.out.println("3. (16-inch) - $16.50");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for pizza size.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for pizza size.");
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
            System.out.println("===== SELECT MEAT TOPPINGS =====");
            System.out.println();

            System.out.println("1. Pepperoni");
            System.out.println("2. Sausage");
            System.out.println("3. Ham");
            System.out.println("4. Bacon");
            System.out.println("5. Chicken");
            System.out.println("6. Meatball");
            System.out.println("0. Done selecting meats");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for meat toppings or 0 to exit meats.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for meat toppings or 0 to exit meats.");
            }

            // Only asks about extra meat if a valid meat topping was selected.
            if (!meat.isEmpty()) {

                boolean extra = false;
                boolean userSelectExtra = true;

                // Keeps asking until the customer selects yes or no for extra meat.
                while (userSelectExtra) {

                    System.out.println();
                    System.out.println("Would you like extra " + meat + "?");
                    System.out.println();

                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.println();

                    System.out.print("Enter your choice: ");

                    // Checks for invalid input before reading the customers choice.
                    if (!myScanner.hasNextInt()) {
                        System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra meat");
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();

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
                            System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra meat");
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
            System.out.println("===== SELECT CHEESE TOPPINGS =====");
            System.out.println();

            System.out.println("1. Mozzarella");
            System.out.println("2. Parmesan");
            System.out.println("3. Ricotta");
            System.out.println("4. Goat Cheese");
            System.out.println("5. Feta");
            System.out.println("0. Done selecting cheeses");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, for cheese toppings or 0 to exit cheeses.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, for cheese toppings or 0 to exit cheeses.");
            }

            // Only asks about extra cheese if a valid cheese topping was selected.
            if (!cheese.isEmpty()) {

                boolean extra = false;
                boolean userSelectExtra = true;

                // Keeps asking until the customer selects yes or no for extra cheese.
                while (userSelectExtra) {

                    System.out.println();
                    System.out.println("Would you like extra " + cheese + "?");
                    System.out.println();

                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.println();

                    System.out.print("Enter your choice: ");

                    // Checks for invalid input before reading the customers choice.
                    if (!myScanner.hasNextInt()) {
                        System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra cheese");
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();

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
                            System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra cheese");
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
            System.out.println("===== SELECT REGULAR TOPPINGS =====");
            System.out.println();

            System.out.println("1. Onions");
            System.out.println("2. Mushrooms");
            System.out.println("3. Bell Peppers");
            System.out.println("4. Olives");
            System.out.println("5. Tomatoes");
            System.out.println("6. Spinach");
            System.out.println("7. Basil");
            System.out.println("8. Pineapple");
            System.out.println("9. Anchovies");
            System.out.println("0. Done selecting regular toppings");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, 7, 8, 9 for regular toppings or 0 to exit regular toppings.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, 7, 8, 9 for regular toppings or 0 to exit regular toppings.");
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
            System.out.println("===== SELECT SAUCES =====");
            System.out.println();

            System.out.println("1. Marinara");
            System.out.println("2. Alfredo");
            System.out.println("3. Pesto");
            System.out.println("4. Bbq");
            System.out.println("5. Buffalo");
            System.out.println("6. Olive Oil");
            System.out.println("0. Done selecting sauce");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for sauce or 0 to exit sauce.");
                myScanner.nextLine();
                continue;
            }

            // Stores the selected sauce toppings and ends the loop.
            int choice = myScanner.nextInt();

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
                    sauce = "Bbq";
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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for sauce or 0 to exit sauce.");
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
            System.out.println("Would you like stuffed crust?");
            System.out.println();

            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no stuffed crust.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            // Updates the pizzas stuffed crust choice using the setter.
            switch (choice) {
                case 1: storePizza.setStuffedCrust(true);
                    running = false;
                    break;

                case 2: storePizza.setStuffedCrust(false);
                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no stuffed crust.");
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
            System.out.println("===== SELECT DRINK SIZE =====");
            System.out.println();

            System.out.println("1. Small - $2.00");
            System.out.println("2. Medium - $2.50");
            System.out.println("3. Large - $3.00");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for drink size");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for drink size");
            }
        }

        // ----- Drink Flavor Selection -----

        // Resets running to true so the next menu loop can start.
        running = true;
        String flavor = "";

        // Keeps asking until the customer selects a valid drink flavor.
        while (running) {

            System.out.println();
            System.out.println("===== SELECT DRINK FLAVOR =====");
            System.out.println();

            System.out.println("1. Cola");
            System.out.println("2. Lemonade");
            System.out.println("3. Iced Tea");
            System.out.println("4. Water");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for drink flavor");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
                    System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for drink flavor");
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
            System.out.println("Your order is empty. Please add an item before checking out.");
            return;
        }

        System.out.println();
        System.out.println("===== CHECKOUT =====");
        System.out.println();

        // Displays all the products and the total price before checkout.
        System.out.println(currentOrder + "\n\nOrder Total: $" + currentOrder.getTotal());
        System.out.println();

        boolean running = true;

        // Keeps asking until the customer confirms or cancels checkout.
        while (running) {

            System.out.println("1. Confirm Checkout");
            System.out.println("0. Cancel Checkout");
            System.out.println();

            System.out.print("Enter your choice: ");

            // Checks for invalid input before reading the customers choice.
            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1 or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            // Uses the customers choice to decide what happens next.
            switch (choice) {

                // Creates a ReceiptFileManager and calls saveReceipt to save the order.
                case 1: receiptFileManager = new ReceiptFileManager();
                    receiptFileManager.saveReceipt(currentOrder);
                    running = false;
                    System.out.println();
                    System.out.println("Your order has been successfully placed!");
                    System.out.println("Thank you for choosing PIZZA-LICIOUS!");

                    // Sets the current order to null so the order screen can return to the home screen.
                    currentOrder = null;
                    break;

                // Cancels the current order and exits the checkout method.
                case 0: cancelOrder();
                    return;

                default:
                    System.out.println("\nInvalid selection. Please enter 1 or 0.");
            }
        }
    }

    // Allows the customer to cancel current order.
    public void cancelOrder() {

        // Sets the current order to null to clear the order after cancel.
        currentOrder = null;
        System.out.println();
        System.out.println("Your order has been canceled.");
    }
}
