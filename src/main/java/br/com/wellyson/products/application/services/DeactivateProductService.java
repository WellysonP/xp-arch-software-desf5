package br.com.wellyson.products.application.services;

import br.com.wellyson.products.application.ports.in.DeactivateProductUseCase;
import br.com.wellyson.products.application.ports.out.FindProductByIdRepositoryPort;
import br.com.wellyson.products.application.ports.out.UpdateProductRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DeactivateProductService implements DeactivateProductUseCase {

    @Inject FindProductByIdRepositoryPort findProductByIdRepositoryPort;
    @Inject UpdateProductRepositoryPort updateProductRepositoryPort;

    @Override
    @Transactional
    public void execute(Long id) {
        Product product = findProductByIdRepositoryPort.findProductById(id);
        product.deactivate();
        updateProductRepositoryPort.update(product);
    }
}
