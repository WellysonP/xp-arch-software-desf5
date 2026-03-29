package br.com.wellyson.orders.adapters.out.persistence.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.wellyson.orders.adapters.out.persistence.entities.OrderEntity;
import br.com.wellyson.orders.adapters.out.persistence.enums.OrderStatusEntity;
import br.com.wellyson.orders.application.ports.out.FindOrdersRepositoryPort;
import br.com.wellyson.orders.domain.enums.OrderStatus;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.mappers.OrderEntityMapper;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindOrdersRepository implements PanacheRepository<OrderEntity>, FindOrdersRepositoryPort {

    @Inject OrderEntityMapper orderEntityMapper;

    @Override
    public PageResult<Order> findOrders(Long clientId, OrderStatus status, PageRequest pageRequest) {
        StringBuilder query = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        if (clientId != null) {
            query.append(" AND clientId = :clientId");
            params.put("clientId", clientId);
        }

        if (status != null) {
            query.append(" AND status = :status");
            params.put("status", OrderStatusEntity.valueOf(status.name()));
        }

        List<Order> content = find(query.toString(), params)
                .page(pageRequest.page(), pageRequest.size())
                .list()
                .stream()
                .map(orderEntityMapper::toOrder)
                .toList();

        long total = count(query.toString(), params);

        return new PageResult<>(content, total);
    }
}
