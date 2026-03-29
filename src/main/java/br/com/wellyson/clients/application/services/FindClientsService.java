package br.com.wellyson.clients.application.services;

import br.com.wellyson.clients.application.ports.in.FindClientsUseCase;
import br.com.wellyson.clients.application.ports.out.FindClientsRepositoryPort;
import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindClientsService implements FindClientsUseCase {

    @Inject FindClientsRepositoryPort repositoryPort;

    @Override
    @Transactional
    public PageResult<Client> execute(String name, ClientStatus status, PageRequest pageRequest) {
        return repositoryPort.findClients(name, status, pageRequest);
    }
}
