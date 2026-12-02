package com.pluralsight;

import com.pluralsight.orders.Order;
import com.pluralsight.receipts.ReceiptFileManager;
import com.pluralsight.ui.UserInterface;

public class Program {
    public static void main(String[] args) {

        UserInterface userInterface = new UserInterface();

        userInterface.displayHomeScreen();

        ReceiptFileManager receiptFileManager = new ReceiptFileManager();
        Order order = new Order();

        receiptFileManager.saveReceipt(order);
    }
}
