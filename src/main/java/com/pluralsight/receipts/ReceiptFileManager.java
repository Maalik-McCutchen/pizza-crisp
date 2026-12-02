package com.pluralsight.receipts;

import com.pluralsight.orders.Order;

import java.io.File;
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





    }
}
