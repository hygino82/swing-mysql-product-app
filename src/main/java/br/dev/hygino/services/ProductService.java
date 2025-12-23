package br.dev.hygino.services;

import br.dev.hygino.dto.ResponseProductDto;
import br.dev.hygino.repositories.ProductRepository;
import br.dev.hygino.repositories.ProductRepositoryDb;
import java.util.List;

public class ProductService {

    private final ProductRepository repository = ProductRepositoryDb.getInstance();

    public List<ResponseProductDto> getProducts() {
        return repository.getAllProducts()
                .stream()
                .map(p -> p.toResponseProductDto())
                .toList();
    }
}
