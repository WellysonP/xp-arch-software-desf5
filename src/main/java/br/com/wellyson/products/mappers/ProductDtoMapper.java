package br.com.wellyson.products.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.products.adapters.in.rest.dtos.ProductResponse;
import br.com.wellyson.products.domain.models.Product;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductDtoMapper {

    ProductResponse toDTO(Product product);
}
