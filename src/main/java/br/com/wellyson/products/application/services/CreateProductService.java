package br.com.wellyson.products.application.services;

import br.com.wellyson.products.application.commands.CreateProductCommand;
import br.com.wellyson.products.application.ports.in.CreateProductUseCase;
import br.com.wellyson.products.application.ports.out.ProductRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CreateProductService implements CreateProductUseCase {

    @Inject ProductRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Product execute(CreateProductCommand command) {
        Product product = new Product();
        product = product.create(command.title(), command.description(), command.category(),
                command.price(), command.discountPercentage(), command.brand(), command.stock(), command.sku());
        return repositoryPort.save(product);
    }
}
