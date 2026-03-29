package br.com.wellyson.orders.application.services;

import br.com.wellyson.orders.application.ports.in.CancelOrderUseCase;
import br.com.wellyson.orders.application.ports.out.FindOrderByIdRepositoryPort;
import br.com.wellyson.orders.application.ports.out.UpdateOrderRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CancelOrderService implements CancelOrderUseCase {

    @Inject FindOrderByIdRepositoryPort findOrderByIdRepositoryPort;
    @Inject UpdateOrderRepositoryPort updateOrderRepositoryPort;

    @Override
    @Transactional
    public void execute(Long id) {
        Order order = findOrderByIdRepositoryPort.findOrderById(id);
        order.cancel();
        updateOrderRepositoryPort.update(order);
    }
}
