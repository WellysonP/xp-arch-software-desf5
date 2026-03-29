package br.com.wellyson.products.adapters.out.persistence.repositories;

import br.com.wellyson.products.adapters.out.persistence.entities.ProductEntity;
import br.com.wellyson.products.application.ports.out.UpdateProductRepositoryPort;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.products.mappers.ProductEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateProductRepository implements PanacheRepository<ProductEntity>, UpdateProductRepositoryPort {

    @Inject ProductEntityMapper productEntityMapper;

    @Override
    public Product update(Product product) {
        ProductEntity entity = productEntityMapper.toEntity(product);
        entity = getEntityManager().merge(entity);
        return productEntityMapper.toProduct(entity);
    }
}
