package br.com.wellyson.products.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.products.adapters.in.rest.dtos.CreateProductRequest;
import br.com.wellyson.products.adapters.in.rest.dtos.UpdateProductRequest;
import br.com.wellyson.products.application.commands.CreateProductCommand;
import br.com.wellyson.products.application.commands.UpdateProductCommand;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductCommandMapper {

    CreateProductCommand create(CreateProductRequest request);

    UpdateProductCommand update(UpdateProductRequest request);
}
