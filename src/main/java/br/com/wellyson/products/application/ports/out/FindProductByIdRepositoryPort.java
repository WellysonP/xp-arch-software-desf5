package br.com.wellyson.products.application.ports.out;

import br.com.wellyson.products.domain.models.Product;

public interface FindProductByIdRepositoryPort {
    Product findProductById(Long id);
}
