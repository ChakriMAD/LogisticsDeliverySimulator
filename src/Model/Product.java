package Model;

public class Product {

    private String name;
    private double weight;

    // Constructor
    public Product(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    // Setters (optional, but useful)
    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}
