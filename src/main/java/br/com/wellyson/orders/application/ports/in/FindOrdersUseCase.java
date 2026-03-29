package br.com.wellyson.orders.application.ports.in;

import br.com.wellyson.orders.domain.enums.OrderStatus;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;

public interface FindOrdersUseCase {
    PageResult<Order> execute(Long clientId, OrderStatus status, PageRequest pageRequest);
}
