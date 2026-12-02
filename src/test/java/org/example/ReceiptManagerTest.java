
package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptManagerTest {

    @TempDir
    File tempFolder;

    @Test
    public void testSaveReceipt() {

        Order order = new Order();
        order.addItem(new Drink("Thai iced tea", "Medium"));

        ReceiptManager manager = new ReceiptManager(tempFolder);

        assertTrue(manager.saveReceipt(order));

        File[] files = tempFolder.listFiles();

        assertNotNull(files);
        assertEquals(1, files.length);
        assertTrue(files[0].isFile());
    }

    @Test
    public void testReceiptContents() throws IOException {

        Order order = new Order();

        order.addItem(new Drink("Jasmine tea", "Large"));
        order.addItem(new Side("Vegetable spring rolls"));

        ReceiptManager manager = new ReceiptManager(tempFolder);

        assertTrue(manager.saveReceipt(order));

        File[] files = tempFolder.listFiles();

        assertNotNull(files);
        assertEquals(1, files.length);

        String contents = Files.readString(files[0].toPath());

        assertTrue(contents.contains("THAI THEORY"));
        assertTrue(contents.contains("Large Jasmine tea"));
        assertTrue(contents.contains("Vegetable spring rolls"));
        assertTrue(contents.contains("Total: $4.50"));
        assertTrue(contents.contains("Thank you for visiting Thai Theory!"));
    }

    @Test
    public void testReceiptFileName() {

        Order order = new Order();
        order.addItem(new Side("Chicken spring rolls"));

        ReceiptManager manager = new ReceiptManager(tempFolder);

        assertTrue(manager.saveReceipt(order));

        File[] files = tempFolder.listFiles();

        assertNotNull(files);
        assertEquals(1, files.length);

        assertTrue(files[0].getName().matches("\\d{8}-\\d{6}\\.txt"));
    }

    @Test
    public void testCreateReceiptFolder() {

        File newFolder = new File(tempFolder, "receipts");

        Order order = new Order();
        order.addItem(new Drink("Coconut water", "Small"));

        ReceiptManager manager = new ReceiptManager(newFolder);

        assertTrue(manager.saveReceipt(order));
        assertTrue(newFolder.exists());
        assertTrue(newFolder.isDirectory());

        File[] files = newFolder.listFiles();

        assertNotNull(files);
        assertEquals(1, files.length);
    }

    @Test
    public void testInvalidReceiptFolder() throws IOException {

        File invalidFolder = new File(tempFolder, "not-a-folder.txt");

        assertTrue(invalidFolder.createNewFile());

        Order order = new Order();
        order.addItem(new Side("Chicken spring rolls"));

        ReceiptManager manager = new ReceiptManager(invalidFolder);

        assertFalse(manager.saveReceipt(order));
    }

    @Test
    public void testPreventReceiptOverwrite() throws IOException {

        ReceiptManager manager = new ReceiptManager(tempFolder);

        LocalDateTime time =
                LocalDateTime.of(2026, 12, 2, 18, 30, 0);

        Order firstOrder = new Order();
        firstOrder.addItem(new Drink("Thai iced tea", "Medium"));

        Order secondOrder = new Order();
        secondOrder.addItem(new Side("Chicken spring rolls"));

        assertTrue(manager.saveReceipt(firstOrder, time));

        File receipt = new File(tempFolder, "20261202-183000.txt");

        assertTrue(receipt.exists());

        String originalContents = Files.readString(receipt.toPath());

        // both orders use the same timestamp
        assertFalse(manager.saveReceipt(secondOrder, time));

        String savedContents = Files.readString(receipt.toPath());

        assertEquals(originalContents, savedContents);
        assertTrue(savedContents.contains("Medium Thai iced tea"));
        assertFalse(savedContents.contains("Chicken spring rolls"));

        File[] files = tempFolder.listFiles();

        assertNotNull(files);
        assertEquals(1, files.length);
    }
}
