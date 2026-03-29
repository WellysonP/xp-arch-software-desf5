package br.com.wellyson.orders.application.ports.out;

import br.com.wellyson.orders.domain.enums.OrderStatus;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;

public interface FindOrdersRepositoryPort {
    PageResult<Order> findOrders(Long clientId, OrderStatus status, PageRequest pageRequest);
}
