package br.com.wellyson.orders.application.ports.in;

import br.com.wellyson.orders.application.commands.CreateOrderCommand;
import br.com.wellyson.orders.domain.models.Order;

public interface CreateOrderUseCase {
    Order execute(CreateOrderCommand command);
}
