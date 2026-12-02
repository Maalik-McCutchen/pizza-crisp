package com.pluralsight.ui;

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

public class UserInterface {

    private Scanner myScanner;
    private Order currentOrder;
    private ReceiptFileManager receiptFileManager;

    public UserInterface() {
        myScanner = new Scanner(System.in);
    }

    public void displayHomeScreen() {

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== PIZZA-LICIOUS =====");
            System.out.println();

            System.out.println("1) New order");
            System.out.println("0) Exit");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            switch (choice) {
                case 1: currentOrder = new Order();
                    displayOrderScreen();
                    break;

                case 0: running = false;
                    System.out.println("\nThank you for visiting PIZZA-LICIOUS!");
                    break;

                default:
                    System.out.println("\nInvalid selection. Please enter 1 or 0.");
            }
        }

        myScanner.close();

    }

    public void displayOrderScreen() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("===== ORDER SCREEN =====");
            System.out.println();

            if (currentOrder.isEmpty()) {
                System.out.println("Your current order is empty.");
                System.out.println();
            } else {
                System.out.println(currentOrder + "\n\nOrder Total: $" + currentOrder.getTotal());
                System.out.println();
            }

            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            switch (choice) {

                case 1: addPizza();
                    break;

                case 2: addDrink();
                    break;

                case 3: addGarlicKnots();
                    break;

                case 4: checkOut();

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

    public void addPizza() {

        boolean running = true;

        String crust = "";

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for crust.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

        running = true;

        int size = 0;

        while (running) {
            System.out.println();
            System.out.println("===== SELECT PIZZA SIZE =====");
            System.out.println();

            System.out.println("1. (8-inch) - $8.50");
            System.out.println("2. (12-inch) - $12.00");
            System.out.println("3. (16-inch) - $16.50");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for pizza size.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

        Pizza storePizza = new Pizza("Pizza", crust, size, false);

        running = true;

        while (running) {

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for meat toppings or 0 to exit meats.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

            if (!meat.isEmpty()) {

                boolean extra = false;

                boolean userSelectExtra = true;

                while (userSelectExtra) {

                    System.out.println();
                    System.out.println("Would you like extra " + meat + "?");
                    System.out.println();

                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.println();

                    System.out.print("Enter your choice: ");

                    if (!myScanner.hasNextInt()) {
                        System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra meat");
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();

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

                Meat storeMeats = new Meat(meat, extra);
                storePizza.addTopping(storeMeats);
            }

        }

        running = true;

        while (running) {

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, for cheese toppings or 0 to exit cheeses.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

            if (!cheese.isEmpty()) {

                boolean extra = false;

                boolean userSelectExtra = true;

                while (userSelectExtra) {

                    System.out.println();
                    System.out.println("Would you like extra " + cheese + "?");
                    System.out.println();

                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.println();

                    System.out.print("Enter your choice: ");

                    if (!myScanner.hasNextInt()) {
                        System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no extra cheese");
                        myScanner.nextLine();
                        continue;
                    }

                    int extraChoice = myScanner.nextInt();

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

                Cheese cheeses = new Cheese(cheese, extra);
                storePizza.addTopping(cheeses);
            }
        }

        running = true;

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, 7, 8, 9 for regular toppings or 0 to exit regular toppings.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

            if (!regularToppings.isEmpty()) {

                RegularTopping storeRegularToppings = new RegularTopping(regularToppings);
                storePizza.addTopping(storeRegularToppings);
            }
        }

        running = true;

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, 4, 5, 6, for sauce or 0 to exit sauce.");
                myScanner.nextLine();
                continue;
            }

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

            if (!sauce.isEmpty()) {

                Sauce storeSauce = new Sauce(sauce);
                storePizza.addTopping(storeSauce);
            }
        }

        running = true;

        while (running) {

            System.out.println();
            System.out.println("Would you like stuffed crust?");
            System.out.println();

            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1 for yes or 2 for no stuffed crust.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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
        currentOrder.addProduct(storePizza);
    }

    public void addDrink() {

        boolean running = true;

        String size = "";

        while (running) {

            System.out.println();
            System.out.println("===== SELECT DRINK SIZE =====");
            System.out.println();

            System.out.println("1. Small - $2.00");
            System.out.println("2. Medium - $2.50");
            System.out.println("3. Large - $3.00");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, or 3 for drink size");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

        running = true;

        String flavor = "";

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

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1, 2, 3, or 4 for drink flavor");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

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

        Drink drink = new Drink("Drink", size, flavor);
        currentOrder.addProduct(drink);

    }

    public void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots("Garlic Knots");
        currentOrder.addProduct(garlicKnots);

    }

    public void checkOut() {

        if (currentOrder.isEmpty()) {
            System.out.println();
            System.out.println("Your order is empty. Please add an item before checking out.");
            return;
        }

        System.out.println();
        System.out.println("===== CHECKOUT =====");
        System.out.println();

        System.out.println(currentOrder + "\n\nOrder Total: $" + currentOrder.getTotal());
        System.out.println();

        boolean running = true;

        while (running) {

            System.out.println("1. Confirm Checkout");
            System.out.println("0. Cancel Checkout");
            System.out.println();

            System.out.print("Enter your choice: ");

            if (!myScanner.hasNextInt()) {
                System.out.println("\nInvalid selection. Please enter 1 or 0.");
                myScanner.nextLine();
                continue;
            }

            int choice = myScanner.nextInt();

            switch (choice) {

                case 1: receiptFileManager = new ReceiptFileManager();
                    receiptFileManager.saveReceipt(currentOrder);
                    running = false;
                    System.out.println();
                    System.out.println("Your order has been successfully placed!");
                    System.out.println("Thank you for choosing PIZZA-LICIOUS!");
                    currentOrder = null;
                    break;

                case 0: cancelOrder();
                    return;

                default:
                    System.out.println("\nInvalid selection. Please enter 1 or 0.");
            }

        }

    }

    public void cancelOrder() {

        currentOrder = null;
        System.out.println();
        System.out.println("Your order has been canceled.");
    }
}
