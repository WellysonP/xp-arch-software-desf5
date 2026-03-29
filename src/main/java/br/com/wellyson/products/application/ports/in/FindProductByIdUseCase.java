package br.com.wellyson.products.application.ports.in;

import br.com.wellyson.products.domain.models.Product;

public interface FindProductByIdUseCase {
    Product execute(Long id);
}
