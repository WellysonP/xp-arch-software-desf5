package br.com.wellyson.orders.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.orders.adapters.out.persistence.entities.OrderEntity;
import br.com.wellyson.orders.domain.models.Order;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrderEntityMapper {

    Order toOrder(OrderEntity entity);

    OrderEntity toEntity(Order order);
}
