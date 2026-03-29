package br.com.wellyson.orders.adapters.out.persistence.repositories;

import br.com.wellyson.orders.adapters.out.persistence.entities.OrderEntity;
import br.com.wellyson.orders.adapters.out.persistence.entities.OrderItemEntity;
import br.com.wellyson.orders.application.ports.out.OrderRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.mappers.OrderEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class OrderRepository implements PanacheRepository<OrderEntity>, OrderRepositoryPort {

    @Inject OrderEntityMapper orderEntityMapper;

    @Override
    public Order save(Order order) {
        OrderEntity entity = orderEntityMapper.toEntity(order);
        for (OrderItemEntity item : entity.getItems()) {
            item.setOrder(entity);
        }
        persist(entity);
        return orderEntityMapper.toOrder(entity);
    }
}
