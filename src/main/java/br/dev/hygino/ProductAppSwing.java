package br.dev.hygino;

import br.dev.hygino.services.ProductService;

public class ProductAppSwing {

    public static void main(String[] args) {
        final ProductService service = new ProductService();

        service.getProducts()
                .forEach(System.out::println);
    }
}
