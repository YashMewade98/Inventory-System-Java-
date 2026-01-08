package AdvanceInventorySystem.src;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;
    private final String FILE_NAME = "inventory.dat";

    public Inventory() {
        products = loadFromFile();
    }

    // Add product
    public void addProduct(Product p) {
        products.add(p);
        saveToFile();
        System.out.println("Product added successfully.");
    }

    // Update product
    public void updateProduct(int id, String name, int quantity, double price) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                p.setQuantity(quantity);
                p.setPrice(price);
                saveToFile();
                System.out.println("Product updated successfully.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    // Delete product
    public void deleteProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                saveToFile();
                System.out.println("Product deleted successfully.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    // Search product
    public void searchProduct(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("Product not found.");
    }

    // View all products
    public void viewInventory() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    // Save to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(products);
        } catch (IOException e) {
            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    // Load from file
    @SuppressWarnings("unchecked")
    private List<Product> loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Product>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading inventory: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
