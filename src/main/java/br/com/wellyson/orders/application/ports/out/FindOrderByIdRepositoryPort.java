package br.com.wellyson.orders.application.ports.out;

import br.com.wellyson.orders.domain.models.Order;

public interface FindOrderByIdRepositoryPort {
    Order findOrderById(Long id);
}
