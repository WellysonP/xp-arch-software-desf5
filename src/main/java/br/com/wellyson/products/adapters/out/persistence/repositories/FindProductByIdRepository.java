package br.com.wellyson.products.adapters.out.persistence.repositories;

import br.com.wellyson.products.adapters.out.persistence.entities.ProductEntity;
import br.com.wellyson.products.application.ports.out.FindProductByIdRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.products.mappers.ProductEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindProductByIdRepository implements PanacheRepository<ProductEntity>, FindProductByIdRepositoryPort {

    @Inject ProductEntityMapper productEntityMapper;

    @Override
    public Product findProductById(Long id) {
        return productEntityMapper.toProduct(findById(id));
    }
}
