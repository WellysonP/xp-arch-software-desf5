package br.com.wellyson.products.application.ports.out;

import br.com.wellyson.products.domain.models.Product;

public interface ProductRepositoryPort {
    Product save(Product product);
}
