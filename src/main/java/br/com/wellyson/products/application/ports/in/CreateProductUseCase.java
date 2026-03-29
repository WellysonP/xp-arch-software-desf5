package br.com.wellyson.products.application.ports.in;

import br.com.wellyson.products.application.commands.CreateProductCommand;
import br.com.wellyson.products.domain.models.Product;

public interface CreateProductUseCase {
    Product execute(CreateProductCommand command);
}
