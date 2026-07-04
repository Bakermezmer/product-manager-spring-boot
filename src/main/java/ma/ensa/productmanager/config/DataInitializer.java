package ma.ensa.productmanager.config;

import ma.ensa.productmanager.entities.Product;
import ma.ensa.productmanager.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initProducts(ProductRepository productRepository) {
        return args -> {

            productRepository.saveAll(List.of(
                    new Product(null, "Ordinateur portable", 8500.0, 10),
                    new Product(null, "Souris sans fil", 180.0, 35),
                    new Product(null, "Clavier mécanique", 650.0, 12),
                    new Product(null, "Écran 24 pouces", 2200.0, 8)
            ));

            System.out.println("------------ LISTE DES PRODUITS ------------");

            productRepository.findAll().forEach(product ->
                    System.out.println(
                            product.getId() + " | " +
                                    product.getName() + " | " +
                                    product.getPrice() + " DH | Quantité : " +
                                    product.getQuantity()
                    )
            );

            System.out.println("------------ RECHERCHE : souris ------------");

            productRepository.findByNameContainsIgnoreCase("souris")
                    .forEach(product -> System.out.println(product.getName()));
        };
    }
}