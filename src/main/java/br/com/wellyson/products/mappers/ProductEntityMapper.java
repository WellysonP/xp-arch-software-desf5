package br.com.wellyson.products.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.products.adapters.out.persistence.entities.ProductEntity;
import br.com.wellyson.products.domain.models.Product;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductEntityMapper {

    Product toProduct(ProductEntity entity);

    ProductEntity toEntity(Product product);
}
