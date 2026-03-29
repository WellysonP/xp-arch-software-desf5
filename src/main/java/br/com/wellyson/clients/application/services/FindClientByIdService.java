package br.com.wellyson.clients.application.services;

import br.com.wellyson.clients.application.ports.in.FindclientByIdUseCase;
import br.com.wellyson.clients.application.ports.out.FindClientByidRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FindClientByIdService implements FindclientByIdUseCase{
    @Inject FindClientByidRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Client execute(Long id) {
        return repositoryPort.findClientById(id);
    }
}
