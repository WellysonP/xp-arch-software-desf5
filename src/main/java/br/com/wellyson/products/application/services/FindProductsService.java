package br.com.wellyson.products.application.services;

import br.com.wellyson.products.application.ports.in.FindProductsUseCase;
import br.com.wellyson.products.application.ports.out.FindProductsRepositoryPort;
import br.com.wellyson.products.domain.enums.ProductStatus;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindProductsService implements FindProductsUseCase {

    @Inject FindProductsRepositoryPort repositoryPort;

    @Override
    @Transactional
    public PageResult<Product> execute(String brand, String category, ProductStatus status, PageRequest pageRequest) {
        return repositoryPort.findProducts(brand, category, status, pageRequest);
    }
}
