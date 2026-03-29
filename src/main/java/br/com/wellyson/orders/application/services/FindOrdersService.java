package br.com.wellyson.orders.application.services;

import br.com.wellyson.orders.application.ports.in.FindOrdersUseCase;
import br.com.wellyson.orders.application.ports.out.FindOrdersRepositoryPort;
import br.com.wellyson.orders.domain.enums.OrderStatus;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindOrdersService implements FindOrdersUseCase {

    @Inject FindOrdersRepositoryPort repositoryPort;

    @Override
    @Transactional
    public PageResult<Order> execute(Long clientId, OrderStatus status, PageRequest pageRequest) {
        return repositoryPort.findOrders(clientId, status, pageRequest);
    }
}
