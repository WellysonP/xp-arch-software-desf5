package br.com.wellyson.orders.application.ports.in;

import br.com.wellyson.orders.domain.models.Order;

public interface FindOrderByIdUseCase {
    Order execute(Long id);
}
