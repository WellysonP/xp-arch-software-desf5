package br.com.wellyson.orders.adapters.out.persistence.repositories;

import br.com.wellyson.orders.adapters.out.persistence.entities.OrderEntity;
import br.com.wellyson.orders.application.ports.out.UpdateOrderRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.mappers.OrderEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateOrderRepository implements PanacheRepository<OrderEntity>, UpdateOrderRepositoryPort {

    @Inject OrderEntityMapper orderEntityMapper;

    @Override
    public Order update(Order order) {
        OrderEntity entity = orderEntityMapper.toEntity(order);
        if (entity.getItems() != null) {
            OrderEntity finalEntity = entity;
            entity.getItems().forEach(item -> item.setOrder(finalEntity));
        }
        entity = getEntityManager().merge(entity);
        return orderEntityMapper.toOrder(entity);
    }
}
