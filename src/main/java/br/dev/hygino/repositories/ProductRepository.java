package br.dev.hygino.repositories;

import br.dev.hygino.model.Product;
import java.util.List;

public interface ProductRepository {

    List<Product> getAllProducts();
}
