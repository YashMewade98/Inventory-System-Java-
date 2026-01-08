package AdvanceInventorySystem.src;

import java.util.Scanner;

public class InventoryMain {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Inventory");
            System.out.println("5. Search Product");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    inventory.addProduct(new Product(id, name, qty, price));
                    break;
                case 2:
                    System.out.print("Enter Product ID to update: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new Product Name: ");
                    name = sc.nextLine();
                    System.out.print("Enter new Quantity: ");
                    qty = sc.nextInt();
                    System.out.print("Enter new Price: ");
                    price = sc.nextDouble();
                    inventory.updateProduct(id, name, qty, price);
                    break;
                case 3:
                    System.out.print("Enter Product ID to delete: ");
                    id = sc.nextInt();
                    inventory.deleteProduct(id);
                    break;
                case 4:
                    inventory.viewInventory();
                    break;
                case 5:
                    sc.nextLine();
                    System.out.print("Enter Product Name to search: ");
                    name = sc.nextLine();
                    inventory.searchProduct(name);
                    break;
                case 0:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
