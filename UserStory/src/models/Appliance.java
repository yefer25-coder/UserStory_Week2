package models;

public class Appliance extends Product {
    public Appliance(String name, double price) {
        super(name, price);
    }

    public String getDescription() {
        return "Electronic device, requires electrical energy to operate.";
    }
}