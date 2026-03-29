package br.com.wellyson.clients.application.services;

import br.com.wellyson.clients.application.ports.in.DeactivateClientUseCase;
import br.com.wellyson.clients.application.ports.out.FindClientByidRepositoryPort;
import br.com.wellyson.clients.application.ports.out.UpdateClientRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DeactivateClientService implements DeactivateClientUseCase {

    @Inject FindClientByidRepositoryPort findClientByidRepositoryPort;
    @Inject UpdateClientRepositoryPort updateClientRepositoryPort;

    @Override
    @Transactional
    public void execute(Long id) {
        Client client = findClientByidRepositoryPort.findClientById(id);
        client.deactivate();
        updateClientRepositoryPort.update(client);
    }
}
