package org.example;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptManagerTest {

    @Test
    public void testSaveReceipt() {
        Order order = new Order();
        order.addItem(new Drink("Thai iced tea", "Medium"));

        ReceiptManager manager = new ReceiptManager();

        assertTrue(manager.saveReceipt(order));
    }

    @Test
    public void testReceiptContents() throws IOException {
        Order order = new Order();

        order.addItem(new Drink("Jasmine tea", "Large"));
        order.addItem(new Side("Vegetable spring rolls"));

        ReceiptManager manager = new ReceiptManager();

        assertTrue(manager.saveReceipt(order));

        File folder = new File("receipts");
        File[] files = folder.listFiles();

        assertNotNull(files);
        assertTrue(files.length > 0);

        boolean receiptFound = false;

        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".txt")) {
                String contents = Files.readString(file.toPath());

                if (contents.contains("Large Jasmine tea")
                        && contents.contains("Vegetable spring rolls")
                        && contents.contains("Total: $4.50")
                        && contents.contains("THAI THEORY")) {

                    receiptFound = true;
                }
            }
        }

        assertTrue(receiptFound);
    }
}