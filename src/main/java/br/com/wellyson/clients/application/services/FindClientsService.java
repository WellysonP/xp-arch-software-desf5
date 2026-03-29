package br.com.wellyson.clients.application.services;

import java.util.List;

import br.com.wellyson.clients.application.ports.in.FindClientsUseCase;
import br.com.wellyson.clients.application.ports.out.FindClientsRepositoryPort;
import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindClientsService implements FindClientsUseCase {

    @Inject FindClientsRepositoryPort repositoryPort;

    @Override
    @Transactional
    public List<Client> execute(String name, ClientStatus status) {
        return repositoryPort.findClients(name, status);
    }
}
