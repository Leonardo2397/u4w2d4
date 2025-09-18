package leonardoferrante.esercizi;

import com.github.javafaker.Faker;
import leonardoferrante.classi.Product;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;


public class Esercizio3 {
    public static void main ( String[] args) {
        Faker faker = new Faker();

        // Genero una lista di prodotti
        List<Product> products = generateProducts(faker, 15);

        // Stampo i prodotti generati
        System.out.println("\n=== Prodotti generati ===");
        products.forEach(System.out::println);


        // trovare il prezzo più alto
        double maxPrice = products.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0.0);

        //filtro prodotti per prezzo
        List<Product> mostExpensiveProducts = products.stream()
                .filter(p -> p.getPrice() == maxPrice)
                .collect(Collectors.toList());

        // stampo risultato
        System.out.println("\\n prodotti più costosi");
        mostExpensiveProducts.forEach(System.out::println);
    }


    // Faker prodotti
    private static List<Product> generateProducts(Faker faker, int m) {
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
}
