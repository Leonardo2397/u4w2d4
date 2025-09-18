package leonardoferrante.esercizi;

import com.github.javafaker.Faker;
import leonardoferrante.classi.Customer;
import leonardoferrante.classi.Order;
import leonardoferrante.classi.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.Map;



public class Esercizio2 {
    public static void main(String[] args) {
        Faker faker = new Faker();
        Random random = new Random();

        // generare lista clienti
        List<Customer> customers = generateCustomers(faker, 5);

        // generare lista prodotti
        List<Product> products = generateProduct(faker, 10);

        // generare lista ordini, ogni ordine deve puntare a un'istanza Customer presa
        // dalla lista generata
        List<Order> orders = generateOrders(faker, random, customers, products, 15);

        // stampo ordini generati
        System.out.println("\nordini generati");
        orders.forEach(System.out::println);


        // esercizio 2
        Map<Customer, Double> totalSalesByCustomer =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(o -> totalOrderAmount(o.getProducts()))
                        ));

                        // stampa risultati
        System.out.println("\n=== Totale vendite per cliente ===");
        totalSalesByCustomer.forEach((customer, total) ->
                System.out.println(customer + " --> Totale acquisti: " + String.format("%.2f", total))
        );
    }


        // faker clienti
        private static List<Customer> generateCustomers(Faker faker, int n) {
            List<Customer> list = new ArrayList<>();
            Random rnd = new Random();
            for (int i = 0; i < n; i++) {
                Customer c = new Customer(i, faker.name().fullName(), rnd.nextInt(3) + 1);
                list.add(c);
            }
            return list;
        }

    //faker prodotti
    private static  List<Product> generateProduct(Faker faker, int m) {
        List<Product> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            double price;
            try {
                price = Double.parseDouble(faker.commerce().price());
            } catch (Exception e) {
                price = 10.0 + i;
            }
            Product p = new Product((long) i,
                    faker.commerce().productName(),
                    faker.commerce().department(),
                    price);
            list.add(p);
        }
        return list;
    }

    //faker ordini
    private static  List<Order> generateOrders(Faker faker, Random rnd, List<Customer> customers, List<Product> products, int k) {
        List<Order> orders = new ArrayList<>();
        String[] statuses = {"created", "shipped", "delivered", "cancelled"};
        for (long i = 0; i < k; i++) {
            Customer customer = customers.get(rnd.nextInt(customers.size()));

            // scelta prodotti
            int numProducts = 1 +rnd.nextInt(5);
            List<Product> orderProducts = new ArrayList<>();
            for (int p = 0; p < numProducts; p++) {
                Product prod = products.get(rnd.nextInt(products.size()));
                orderProducts.add(prod);
            }

            LocalDate orderDate = LocalDate.now().minusDays(rnd.nextInt(30));
            LocalDate deliveryDate = LocalDate.now().plusDays(1 + rnd.nextInt(10));

            Order order = new Order(i,
                    statuses[rnd.nextInt(statuses.length)],
                    orderDate,
                    deliveryDate,
                    orderProducts,
                    customer);
            orders.add(order);
        }
        return orders;
    }

    // calcolo totale di un ordine
private static  double totalOrderAmount(List<Product> products) {
    return products.stream()
            .filter(Objects::nonNull)
            .mapToDouble(p -> p.getPrice() == null ? 0.0 : p.getPrice())
            .sum();
    }
}