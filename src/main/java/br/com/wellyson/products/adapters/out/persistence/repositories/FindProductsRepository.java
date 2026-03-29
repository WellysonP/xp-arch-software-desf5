package br.com.wellyson.products.adapters.out.persistence.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.wellyson.products.adapters.out.persistence.entities.ProductEntity;
import br.com.wellyson.products.adapters.out.persistence.enums.ProductStatusEntity;
import br.com.wellyson.products.application.ports.out.FindProductsRepositoryPort;
import br.com.wellyson.products.domain.enums.ProductStatus;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.products.mappers.ProductEntityMapper;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindProductsRepository implements PanacheRepository<ProductEntity>, FindProductsRepositoryPort {

    @Inject ProductEntityMapper productEntityMapper;

    @Override
    public PageResult<Product> findProducts(String brand, String category, ProductStatus status, PageRequest pageRequest) {
        StringBuilder query = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        if (brand != null && !brand.isBlank()) {
            query.append(" AND lower(brand) LIKE :brand");
            params.put("brand", "%" + brand.toLowerCase() + "%");
        }

        if (category != null && !category.isBlank()) {
            query.append(" AND lower(category) LIKE :category");
            params.put("category", "%" + category.toLowerCase() + "%");
        }

        if (status != null) {
            query.append(" AND status = :status");
            params.put("status", ProductStatusEntity.valueOf(status.name()));
        }

        List<Product> content = find(query.toString(), params)
                .page(pageRequest.page(), pageRequest.size())
                .list()
                .stream()
                .map(productEntityMapper::toProduct)
                .toList();

        long total = count(query.toString(), params);

        return new PageResult<>(content, total);
    }
}
