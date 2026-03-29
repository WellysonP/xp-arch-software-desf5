package br.com.wellyson.products.application.ports.out;

import br.com.wellyson.products.domain.enums.ProductStatus;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;

public interface FindProductsRepositoryPort {
    PageResult<Product> findProducts(String brand, String category, ProductStatus status, PageRequest pageRequest);
}
