package br.dev.hygino.repositories;

import br.dev.hygino.model.Product;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductRepositoryMock implements ProductRepository {

    private static ProductRepositoryMock instance;

    public static ProductRepositoryMock getInstance() {
        if (instance == null) {
            instance = new ProductRepositoryMock();
        }
        return instance;
    }

    private ProductRepositoryMock() {
    }

    private final List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(1, "TV", 900.45, LocalDateTime.of(2025, 12, 22, 21, 55), null),
            new Product(2, "Smartphone", 1200.00, LocalDateTime.now(), null),
            new Product(3, "Notebook", 3500.99, LocalDateTime.now().minusDays(1), null),
            new Product(4, "Fone de Ouvido", 150.00, LocalDateTime.now(), null),
            new Product(5, "Monitor 4K", 1850.50, LocalDateTime.now(), null)
    ));

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

}
