package app;


import management.Inventory;
import models.Food;
import models.Appliance;
import models.Product;

import javax.swing.JOptionPane;

public class MiniStoreApp {

    private static Inventory inventory = new Inventory();
    private static StringBuilder finalReceipt = new StringBuilder();

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            String optionStr = JOptionPane.showInputDialog(
                null,
                "MiniStore - Main Menu\n" +
                "1. Add product\n" +
                "2. List inventory\n" +
                "3. Buy product\n" +
                "4. Statistics\n" +
                "5. Search product\n" +
                "6. Exit\n\n" +
                "Enter your option:",
                "Menu",
                JOptionPane.PLAIN_MESSAGE
            );

            if (optionStr == null) {
                exit = true;
                continue;
            }
            try {
                int option = Integer.parseInt(optionStr);
                switch (option) {
                    case 1:
                        addProduct();
                        break;
                    case 2:
                        listInventory();
                        break;
                    case 3:
                        buyProduct();
                        break;
                    case 4:
                        showStatistics();
                        break;
                    case 5:
                        searchProduct();
                        break;
                    case 6:
                        exit = true;
                        showFinalReceipt();
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        }
    }

    private static void addProduct() {
        String typeStr = JOptionPane.showInputDialog("Enter product type:\n1. Food\n2. Appliance");
        if (typeStr == null) return;

        try {
            int type = Integer.parseInt(typeStr);
            String name = JOptionPane.showInputDialog("Enter product name:");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name cannot be empty.");
                return;
            }

            String priceStr = JOptionPane.showInputDialog("Enter price:");
            double price = Double.parseDouble(priceStr);
            if (price <= 0) {
                JOptionPane.showMessageDialog(null, "Price must be a positive value.");
                return;
            }

            String stockStr = JOptionPane.showInputDialog("Enter stock:");
            int stock = Integer.parseInt(stockStr);
            if (stock <= 0) {
                JOptionPane.showMessageDialog(null, "Stock must be a positive value.");
                return;
            }

            Product newProduct;
            if (type == 1) {
                newProduct = new Food(name, price);
            } else if (type == 2) {
                newProduct = new Appliance(name, price);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid product type.");
                return;
            }
            inventory.addProduct(newProduct, stock);
            JOptionPane.showMessageDialog(null, "Product added successfully.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers for price and stock.");
        }
    }

    private static void listInventory() {
        String inventoryStr = inventory.listInventory();
        JOptionPane.showMessageDialog(null, inventoryStr, "Product Inventory", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void buyProduct() {
        String name = JOptionPane.showInputDialog("Enter the name of the product to buy:");
        if (name == null || name.trim().isEmpty()) return;

        try {
            String quantityStr = JOptionPane.showInputDialog("Enter quantity:");
            int quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(null, "Quantity must be a positive value.");
                return;
            }

            if (inventory.buyProduct(name, quantity)) {
                JOptionPane.showMessageDialog(null, "Purchase successful. Stock updated.");
                finalReceipt.append("Product: ").append(name).append(" - Quantity: ").append(quantity).append("\n");
            } else {
                JOptionPane.showMessageDialog(null, "Error: Product not found or insufficient stock.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number for quantity.");
        }
    }

    private static void showStatistics() {
        String statistics = inventory.getStatistics();
        JOptionPane.showMessageDialog(null, statistics, "Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void searchProduct() {
        String name = JOptionPane.showInputDialog("Enter the name (or part of it) to search:");
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name cannot be empty.");
            return;
        }
        String result = inventory.searchProduct(name);
        JOptionPane.showMessageDialog(null, result, "Search Results", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showFinalReceipt() {
        String receipt = "Purchase Receipt\n"
                      + "==================\n"
                      + finalReceipt.toString()
                      + "\nFinal total: $" + String.format("%.2f", inventory.getTotalPurchases());
        JOptionPane.showMessageDialog(null, receipt, "Final Purchase Receipt", JOptionPane.INFORMATION_MESSAGE);
    }
}