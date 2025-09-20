package management;


import models.Product;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private List<Product> productList;
    private Map<String, Integer> productStock;
    private double totalPurchases;

    public Inventory() {
        this.productList = new ArrayList<>();
        this.productStock = new HashMap<>();
        this.totalPurchases = 0.0;
    }

    public void addProduct(Product product, int stock) {
        if (productStock.containsKey(product.getName())) {
            productStock.put(product.getName(), productStock.get(product.getName()) + stock);
        } else {
            productList.add(product);
            productStock.put(product.getName(), stock);
        }
    }

    public String listInventory() {
        StringBuilder inventoryStr = new StringBuilder();
        if (productList.isEmpty()) {
            return "Inventory is empty.";
        }
        for (Product p : productList) {
            inventoryStr.append("Name: ").append(p.getName()).append("\n")
                    .append("Price: $").append(String.format("%.2f", p.getPrice())).append("\n")
                    .append("Stock: ").append(productStock.get(p.getName())).append("\n")
                    .append("Description: ").append(p.getDescription()).append("\n\n");
        }
        return inventoryStr.toString();
    }

    public boolean buyProduct(String name, int quantity) {
        if (productStock.containsKey(name)) {
            int currentStock = productStock.get(name);
            if (currentStock >= quantity) {
                productStock.put(name, currentStock - quantity);
                Product product = findProductByName(name);
                totalPurchases += product.getPrice() * quantity;
                return true;
            }
        }
        return false;
    }

    private Product findProductByName(String name) {
        for (Product p : productList) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
    
    public String searchProduct(String name) {
        StringBuilder result = new StringBuilder();
        boolean found = false;
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                result.append("Name: ").append(p.getName()).append("\n")
                         .append("Price: $").append(String.format("%.2f", p.getPrice())).append("\n")
                         .append("Stock: ").append(productStock.get(p.getName())).append("\n")
                         .append("Description: ").append(p.getDescription()).append("\n\n");
                found = true;
            }
        }
        return found ? result.toString() : "No matches found.";
    }

    public String getStatistics() {
        if (productList.isEmpty()) {
            return "No products to show statistics.";
        }

        Product mostExpensive = productList.get(0);
        Product cheapest = productList.get(0);

        for (Product p : productList) {
            if (p.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = p;
            }
            if (p.getPrice() < cheapest.getPrice()) {
                cheapest = p;
            }
        }
        return "Most expensive product: " + mostExpensive.getName() + " ($" + String.format("%.2f", mostExpensive.getPrice()) + ")\n"
             + "Cheapest product: " + cheapest.getName() + " ($" + String.format("%.2f", cheapest.getPrice()) + ")";
    }

    public double getTotalPurchases() {
        return totalPurchases;
    }
}