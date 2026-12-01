package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    public boolean saveReceipt(Order order) {

        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter fileFormat =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        DateTimeFormatter receiptFormat =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        String fileName = now.format(fileFormat) + ".txt";

        File receipt = new File(folder, fileName);

        try (FileWriter writer = new FileWriter(receipt)) {

            writer.write("================================\n");
            writer.write("          THAI THEORY\n");
            writer.write("       Modern Thai Kitchen\n");
            writer.write("================================\n\n");

            writer.write("Date: " + now.format(receiptFormat) + "\n\n");

            writer.write(order.getOrderDetails());

            writer.write("\nThank you for visiting Thai Theory!\n");

            return true;

        } catch (IOException e) {
            System.out.println("Unable to save receipt.");
            return false;
        }
    }
}