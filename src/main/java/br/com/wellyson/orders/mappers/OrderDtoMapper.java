package br.com.wellyson.orders.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.orders.adapters.in.rest.dtos.OrderResponse;
import br.com.wellyson.orders.domain.models.Order;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrderDtoMapper {

    OrderResponse toDTO(Order order);
}
