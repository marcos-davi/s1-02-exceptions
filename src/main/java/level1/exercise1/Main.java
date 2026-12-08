package level1.exercise1;

public class Main {
    public static void main(String[] args) {
        Sale sale = new Sale();
        try {
            sale.calculateTotalPrice();
        } catch (EmptySaleException e) {
            System.out.println(e.getMessage());
        }

        sale.addProduct(new Product("feijao", 10.4));
        sale.addProduct(new Product("junior", 5.5));

        try {
            sale.addProduct(new Product(" ", 10.0));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            sale.addProduct(new Product("roupa", -10));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            sale.calculateTotalPrice();
        } catch (EmptySaleException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(sale.getTotalPrice());

        try {
            sale.getProducts().get(20);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

    }
}
