package br.com.wellyson.orders.adapters.out.persistence.repositories;

import br.com.wellyson.orders.adapters.out.persistence.entities.OrderEntity;
import br.com.wellyson.orders.application.ports.out.FindOrderByIdRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.mappers.OrderEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class FindOrderByIdRepository implements PanacheRepository<OrderEntity>, FindOrderByIdRepositoryPort {

    @Inject OrderEntityMapper orderEntityMapper;

    @Override
    public Order findOrderById(Long id) {
        OrderEntity entity = findById(id);
        if (entity == null) {
            throw new NotFoundException("Pedido não encontrado: " + id);
        }
        return orderEntityMapper.toOrder(entity);
    }
}
