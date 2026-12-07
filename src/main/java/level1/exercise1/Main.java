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

        sale.addProduct(new Product(" ", -0));
        System.out.println(sale.getTotalPrice());

    }
}
