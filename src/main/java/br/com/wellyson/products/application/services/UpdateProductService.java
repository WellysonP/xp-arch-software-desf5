package br.com.wellyson.products.application.services;

import br.com.wellyson.products.application.commands.UpdateProductCommand;
import br.com.wellyson.products.application.ports.in.UpdateProductUseCase;
import br.com.wellyson.products.application.ports.out.FindProductByIdRepositoryPort;
import br.com.wellyson.products.application.ports.out.UpdateProductRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UpdateProductService implements UpdateProductUseCase {

    @Inject FindProductByIdRepositoryPort findProductByIdRepositoryPort;
    @Inject UpdateProductRepositoryPort updateProductRepositoryPort;

    @Override
    @Transactional
    public Product execute(Long id, UpdateProductCommand command) {
        Product product = findProductByIdRepositoryPort.findProductById(id);
        product.update(command.title(), command.description(), command.category(),
                command.price(), command.discountPercentage(), command.brand(), command.stock());
        return updateProductRepositoryPort.update(product);
    }
}
