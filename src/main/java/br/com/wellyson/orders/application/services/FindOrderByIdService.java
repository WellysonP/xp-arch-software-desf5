package br.com.wellyson.orders.application.services;

import br.com.wellyson.orders.application.ports.in.FindOrderByIdUseCase;
import br.com.wellyson.orders.application.ports.out.FindOrderByIdRepositoryPort;
import br.com.wellyson.orders.domain.models.Order;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindOrderByIdService implements FindOrderByIdUseCase {

    @Inject FindOrderByIdRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Order execute(Long id) {
        return repositoryPort.findOrderById(id);
    }
}
