package br.com.wellyson.products.application.ports.in;

import br.com.wellyson.products.application.commands.UpdateProductCommand;
import br.com.wellyson.products.domain.models.Product;

public interface UpdateProductUseCase {
    Product execute(Long id, UpdateProductCommand command);
}
