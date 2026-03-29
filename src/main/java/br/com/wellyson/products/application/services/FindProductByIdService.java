package br.com.wellyson.products.application.services;

import br.com.wellyson.products.application.ports.in.FindProductByIdUseCase;
import br.com.wellyson.products.application.ports.out.FindProductByIdRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindProductByIdService implements FindProductByIdUseCase {

    @Inject FindProductByIdRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Product execute(Long id) {
        return repositoryPort.findProductById(id);
    }
}
