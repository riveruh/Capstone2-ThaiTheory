
package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    private File folder;

    public ReceiptManager() {
        this(new File("receipts"));
    }

    public ReceiptManager(File folder) {
        this.folder = folder;
    }

    public boolean saveReceipt(Order order) {
        return saveReceipt(order, LocalDateTime.now());
    }

    boolean saveReceipt(Order order, LocalDateTime now) {

        if (!folder.exists() && !folder.mkdirs()) {
            System.out.println("Unable to create receipt folder.");
            return false;
        }

        DateTimeFormatter fileFormat =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        DateTimeFormatter receiptFormat =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        String fileName = now.format(fileFormat) + ".txt";

        File receipt = new File(folder, fileName);

        try {

            // prevent an existing receipt from being overwritten
            if (!receipt.createNewFile()) {
                System.out.println("A receipt already exists for this time. Please try again.");
                return false;
            }

            try (FileWriter writer = new FileWriter(receipt)) {

                writer.write("================================\n");
                writer.write("          THAI THEORY\n");
                writer.write("       Modern Thai Kitchen\n");
                writer.write("================================\n\n");

                writer.write("Date: " + now.format(receiptFormat) + "\n\n");

                writer.write(order.getOrderDetails());

                writer.write("\nThank you for visiting Thai Theory!\n");

            } catch (IOException e) {
                // remove the incomplete receipt if writing fails
                receipt.delete();
                throw e;
            }

            return true;

        } catch (IOException e) {
            System.out.println("Unable to save receipt.");
            return false;
        }
    }
}
