package br.com.wellyson.orders.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.orders.adapters.in.rest.dtos.CreateOrderRequest;
import br.com.wellyson.orders.application.commands.CreateOrderCommand;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrderCommandMapper {

    CreateOrderCommand toCreateCommand(CreateOrderRequest request);
}
