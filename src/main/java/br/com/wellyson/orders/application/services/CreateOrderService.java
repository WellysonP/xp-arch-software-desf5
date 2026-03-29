package br.com.wellyson.orders.application.services;

import java.util.List;

import br.com.wellyson.orders.application.commands.CreateOrderCommand;
import br.com.wellyson.orders.application.ports.in.CreateOrderUseCase;
import br.com.wellyson.orders.application.ports.out.OrderRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.domain.models.OrderItem;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CreateOrderService implements CreateOrderUseCase {

    @Inject OrderRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Order execute(CreateOrderCommand command) {
        List<OrderItem> items = command.items().stream()
                .map(i -> new OrderItem(i.productId(), i.quantity(), i.unitPrice()))
                .toList();
        Order order = new Order();
        order = order.create(command.clientId(), items);
        return repositoryPort.save(order);
    }
}
