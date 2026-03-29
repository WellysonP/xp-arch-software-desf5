package br.com.wellyson.products.adapters.out.persistence.repositories;

import br.com.wellyson.products.adapters.out.persistence.entities.ProductEntity;
import br.com.wellyson.products.application.ports.out.ProductRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.products.mappers.ProductEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<ProductEntity>, ProductRepositoryPort {

    @Inject ProductEntityMapper productEntityMapper;

    @Override
    public Product save(Product product) {
        ProductEntity entity = productEntityMapper.toEntity(product);
        persist(entity);
        return productEntityMapper.toProduct(entity);
    }
}
