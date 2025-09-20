package models;

public class Food extends Product {
    public Food(String name, double price) {
        super(name, price);
    }

    public String getDescription() {
        return "Food product, consumable and perishable.";
    }
}