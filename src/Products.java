/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
import java.util.Scanner;

/**
 * COM1321 Assignment - Extreme IT Products
 * Student Name: TSHIKOSI NDIVHUWO KERIN
 * Student Number:25076330
 */
public class Products {

    private final ArrayList<Product> productList;
    private final Scanner scanner;
    private int nextCodeNumber;
    
    private static final String[] CATEGORIES = {
        "Desktop Computer", "Laptop", "Tablet", "Printer", "Gaming Console"
    };

    public Products() {
        productList = new ArrayList<>();
        scanner = new Scanner(System.in);
        nextCodeNumber = 1;
    }

    public int DisplayMenu() {
        System.out.println("\n===================================");
        System.out.println("   EXTREME IT PRODUCTS - MAIN MENU");
        System.out.println("===================================");
        System.out.println("1. Capture New Product");
        System.out.println("2. Search for a Product");
        System.out.println("3. Delete a Product");
        System.out.println("4. Update a Product");
        System.out.println("5. View Product Report");
        System.out.println("6. Exit Application");
        System.out.print("Please select an option (1-6): ");

        int choice = readInt();
        return choice;
    }

    public void CaptureProduct() {
        System.out.println("\n--- Capture New Product ---");

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        String category = captureValidCategory();

        System.out.print("Enter Product Price: R");
        double price = readDouble();

        System.out.print("Enter Stock Level (quantity): ");
        int stock = readInt();

        System.out.println("Select Warranty Option:");
        System.out.println("1. Six-month warranty");
        System.out.println("Any other key. Two-year warranty");
        System.out.print("Your choice: ");
        String warrantyChoice = scanner.nextLine().trim();
        String warranty = warrantyChoice.equals("1") ? "6 Months" : "2 Years";

        String code = String.format("P%03d", nextCodeNumber);
        nextCodeNumber++;

        Product newProduct = new Product(code, name, category, price, stock, warranty);
        SaveProduct(newProduct);

        System.out.println("\nProduct details successfully saved!");
        System.out.println("Your product code is: " + code + " (you will need this to search, update or delete this product).");
    }
    
    private String captureValidCategory() {
        while (true) {
            System.out.println("Select a Product Category:");
            for (int i = 0; i < CATEGORIES.length; i++) {
                System.out.println((i + 1) + ". " + CATEGORIES[i]);
            }
            System.out.print("Your choice: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= CATEGORIES.length) {
                    return CATEGORIES[choice - 1];
                }
            } catch (NumberFormatException e) {
                
            }
            System.out.println("Invalid category selection. Please try again.\n");
        }
    }

    public void SaveProduct(Product product) {
        productList.add(product);
    }

    public void SearchProduct() {
        System.out.println("\n--- Search for a Product ---");
        System.out.print("Enter Product Code: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        if (found != null) {
            System.out.println("\nProduct Found:");
            System.out.println(found);
        } else {
            System.out.println("\nError: No product could be located with code '" + code + "'.");
        }
    }

    private Product findProductByCode(String code) {
    for (Product product : productList) {
        if (product.getProductCode().equalsIgnoreCase(code)) {
            return product;
        }
    }
    return null;
}
    
    public void DeleteProduct() {
        System.out.println("\n--- Delete a Product ---");
        System.out.print("Enter Product Code to delete: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        if (found == null) {
            System.out.println("Error: No product could be located with code '" + code + "'.");
            return;
        }

        System.out.println(found);
        System.out.print("Are you sure you want to delete this product? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            productList.remove(found);
            System.out.println("Product " + code + " has been deleted successfully.");
        } else {
            System.out.println("Delete cancelled. Product was not removed.");
        }
    }

    public void UpdateProduct() {
        System.out.println("\n--- Update a Product ---");
        System.out.print("Enter Product Code to update: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        if (found == null) {
            System.out.println("Error: No product could be located with code '" + code + "'.");
            return;
        }

        System.out.println("Current details:\n" + found);
        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Warranty");
        System.out.println("2. Price");
        System.out.println("3. Stock Level");
        System.out.print("Your choice: ");
        int choice = readInt();

        switch (choice) {
            case 1 ->             {
                System.out.println("Select new Warranty Option:");
                System.out.println("1. Six-month warranty");
                System.out.println("Any other key. Two-year warranty");
                System.out.print("Your choice: ");
                String warrantyChoice = scanner.nextLine().trim();
                found.setWarranty(warrantyChoice.equals("1") ? "6 Months" : "2 Years");
                System.out.println("Warranty updated successfully.");
            }

            case 2 -> {
                System.out.print("Enter new Price: R");
                double newPrice = readDouble();
                found.setPrice(newPrice);
                System.out.println("Price updated successfully.");
            }
            case 3 -> {
                System.out.print("Enter new Stock Level: ");
                int newStock = readInt();
                found.setStockLevel(newStock);
                System.out.println("Stock level updated successfully.");
            }
            default -> System.out.println("Invalid option. No changes were made.");
        }
    }

    public void DisplayReport() {
        System.out.println("\n===================================");
        System.out.println("        PRODUCT REPORT");
        System.out.println("===================================");

        if (productList.isEmpty()) {
            System.out.println("No products have been captured yet.");
            return;
        }

        double grandTotalValue = 0;
        int grandTotalStock = 0;

        for (Product p : productList) {
            
            ReportData report = new ReportData();
            report.setProductCode( p.getProductCode());
            report.setProductName(p.getProductName());
            report.setCategory(p.getCategory());
            report.setPrice(p.getPrice());
            report.setStockLevel(p.getStockLevel());
            report.setWarranty(p.getWarranty());
            report.setTotalStockValue(p.getPrice() * p.getStockLevel());

            System.out.println("-----------------------------------");
            System.out.println("Code          : " + report.getProductCode());
            System.out.println("Name          : " + report.getProductName());
            System.out.println("Category      : " + report.getCategory());
            System.out.println("Price         : R" + String.format("%.2f", report.getPrice()));
            System.out.println("Stock Level   : " + report.getStockLevel());
            System.out.println("Warranty      : " + report.getWarranty());
            System.out.println("Stock Value   : R" + String.format("%.2f", report.getTotalStockValue()));

            grandTotalValue += report.getTotalStockValue();
            grandTotalStock += report.getStockLevel();
        }

        System.out.println("-----------------------------------");
        System.out.println("Total Products in stock : " + grandTotalStock + " units");
        System.out.println("Total Stock Value        : R" + String.format("%.2f", grandTotalValue));
    }

    public void ExitApplication() {
        try (scanner) {
            System.out.println("\nThank you for using the Extreme IT Products system. Goodbye!");
        }
    }

    private int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}    