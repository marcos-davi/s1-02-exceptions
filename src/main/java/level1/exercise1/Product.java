package level1.exercise1;

public class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        if(name == null || name.isEmpty() || price <= 0) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
