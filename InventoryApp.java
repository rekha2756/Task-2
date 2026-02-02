// InventoryApp.java
// Main class for Inventory Management System

import java.util.ArrayList;
import java.util.Scanner;

public class InventoryApp {

    // Store products in memory
    private static ArrayList<Product> inventory = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // CREATE
    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        inventory.add(new Product(id, name, qty, price));
        System.out.println("Product added successfully!");
    }

    // READ
    private static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\n--- Product List ---");
        for (Product product : inventory) {
            System.out.println(product);
        }
    }

    // UPDATE
    private static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        for (Product product : inventory) {
            if (product.getProductId() == id) {

                sc.nextLine();
                System.out.print("Enter new name: ");
                product.setProductName(sc.nextLine());

                System.out.print("Enter new quantity: ");
                product.setQuantity(sc.nextInt());

                System.out.print("Enter new price: ");
                product.setPrice(sc.nextDouble());

                System.out.println("Product updated successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    // DELETE
    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        for (Product product : inventory) {
            if (product.getProductId() == id) {
                inventory.remove(product);
                System.out.println("Product deleted successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }
}
