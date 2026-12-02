package com.pluralsight.receipts;

import com.pluralsight.orders.Order;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {

    public void saveReceipt(Order order) {

        LocalDateTime currentDateTime;
        DateTimeFormatter formatter;
        String formattedDateTime;
        String fileName;
        File receipts;

        currentDateTime = LocalDateTime.now();
        formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        formattedDateTime = currentDateTime.format(formatter);

        fileName =  formattedDateTime + ".txt";
        receipts = new File("receipts");



        if (!receipts.exists()) {

            try {

                boolean newFolder = receipts.mkdir();

                if (!newFolder) {
                    System.out.println("Folder could not be created.");
                    return;
                }

            } catch (Exception e) {
                System.err.println("An error occurred while creating the receipts folder.");
                return;
            }
        }

        if (!receipts.isDirectory()) {

            System.out.println("The receipts path is not a valid directory.");
            return;
        }

        File receiptsFile = new File(receipts, fileName);

        try {

            FileWriter writer = new FileWriter(receiptsFile);

            writer.write(order.toString());
            writer.write("\n\nOrder Total: $" + order.getTotal());

            writer.close();

        } catch (Exception e) {
            System.out.println("An error occurred when creating a new file");

        }
    }
}
