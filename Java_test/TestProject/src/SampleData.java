import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class SampleData {

    /**
     * Prebuilt list of sample products.
     */
    public static List<Product> products() {
        return Arrays.asList(
                new Product(1L, "iPhone 14", "Electronics", 999.99),
                new Product(2L, "Galaxy S22", "Electronics", 899.99),
                new Product(3L, "Office Chair", "Furniture", 199.99),
                new Product(4L, "Notebook", "Stationery", 2.99),
                new Product(5L, "MacBook Air", "Electronics", 1249.99),
                new Product(6L, "Office sofa", "Furniture", 999.99)
        );
    }

    /**
     * Prebuilt list of sample customers.
     */
    public static List<Customer> customers() {
        return Arrays.asList(
                new Customer(1L, "Alice", 1),
                new Customer(2L, "Bob", 2),
                new Customer(3L, "Charlie", 3)
        );
    }

    /**
     * Prebuilt list of sample orders referencing the sample products & customers.
     */
    public static List<Order> orders() {
        List<Product> products = products();
        List<Customer> customers = customers();

        Product p1 = products.get(0);
        Product p2 = products.get(1);
        Product p3 = products.get(2);
        Product p4 = products.get(3);
        Product p5 = products.get(4);

        Customer c1 = customers.get(0);
        Customer c2 = customers.get(1);
        Customer c3 = customers.get(2);

        return Arrays.asList(
                new Order(1L, "DELIVERED", LocalDate.of(2023, 5, 10), LocalDate.of(2023, 5, 15), Arrays.asList(p1, p4), c1),
                new Order(2L, "PENDING", LocalDate.of(2023, 5, 12), LocalDate.of(2023, 5, 18), Arrays.asList(p2, p3), c2),
                new Order(3L, "SHIPPED", LocalDate.of(2023, 6, 1), LocalDate.of(2023, 6, 7), Arrays.asList(p5), c1),
                new Order(4L, "CANCELLED", LocalDate.of(2023, 4, 5), LocalDate.of(2023, 4, 10), Arrays.asList(p4), c3)
        );
    }
}
