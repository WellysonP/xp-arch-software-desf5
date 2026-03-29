package br.com.wellyson.orders.application.ports.out;

import br.com.wellyson.orders.domain.models.Order;

public interface UpdateOrderRepositoryPort {
    Order update(Order order);
}
