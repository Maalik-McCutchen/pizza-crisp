package com.pluralsight.receipts;

import com.pluralsight.orders.Order;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
Handles saving receipts for completed customer orders.
Uses the current date and time to create a receipt file name.
Creates the receipts folder if it does not exist.
Saves the order details and total price to a text file.
*/

public class ReceiptFileManager {

    // Saves the customers order to a receipt file.
    public void saveReceipt(Order order) {

        LocalDateTime currentDateTime;
        DateTimeFormatter formatter;
        String formattedDateTime;
        String fileName;
        File receipts;

        // Gets the current date and time and formats it for the file name.
        currentDateTime = LocalDateTime.now();
        formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        formattedDateTime = currentDateTime.format(formatter);

        // Adds the .txt extension to the file name.
        // Sets the folder where the receipts will be saved.
        fileName =  formattedDateTime + ".txt";
        receipts = new File("receipts");

        // Checks if the receipts folder does not exist.
        if (!receipts.exists()) {

            try {
                // Uses .mkdir to create the receipts' folder.
                boolean newFolder = receipts.mkdir();

                // Stops the method if the folder could not be created.
                if (!newFolder) {
                    System.out.println("Folder could not be created.");
                    return;
                }
                // Handles errors that occur while creating the folder.
            } catch (Exception e) {
                System.err.println("An error occurred while creating the receipts folder.");
                return;
            }
        }

        // Makes sure the receipts path is a folder and not a file.
        if (!receipts.isDirectory()) {
            System.out.println("The receipts path is not a valid directory.");
            return;
        }
        // Combines the receipts folder and file name into one file path.
        File receiptsFile = new File(receipts, fileName);

        try {
            // Uses FileWriter to create and write to the receipt file.
            FileWriter writer = new FileWriter(receiptsFile);

            // Writes the restaurant name and slogan.
            writer.write("================================\n");
            writer.write("          PIZZA CRISP\n");
            writer.write("Your Pizza. Your Way. Extra Crispy.\n");
            writer.write("================================\n\n");

            // Writes the order details heading.
            writer.write("--------- ORDER DETAILS --------\n\n");

            // Writes the order details and total price to the receipt.
            writer.write(order.toString());
            writer.write("\n\n--------------------------------\n");
            writer.write("Order Total: $" + order.getTotal() + "\n");
            writer.write("================================\n\n");
            writer.write("Thank you for choosing PIZZA CRISP!\n");

            // Closes the writer after writing the receipt.
            writer.close();

            // Handles errors that occur while creating or writing to the file.
        } catch (Exception e) {
            System.out.println("An error occurred when creating a new file");
        }
    }
}
