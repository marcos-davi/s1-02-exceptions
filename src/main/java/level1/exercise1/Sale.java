package level1.exercise1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sale {
    private final List<Product> products = new ArrayList<>();
    private double totalPrice;

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException();
        }
        products.add(product);
    }
    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public void calculateTotalPrice() throws EmptySaleException {
        if (products.isEmpty()) {
            throw new EmptySaleException("To make a sale you must first add products");
        }
        totalPrice = 0.0;
        for (Product product : products) {
             totalPrice += product.getPrice();
        }



    }
}
