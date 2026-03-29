package br.com.wellyson.clients.application.services;

import br.com.wellyson.clients.application.commands.UpdateClientCommand;
import br.com.wellyson.clients.application.ports.in.UpdateClientUseCase;
import br.com.wellyson.clients.application.ports.out.FindClientByidRepositoryPort;
import br.com.wellyson.clients.application.ports.out.UpdateClientRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UpdateClientService implements UpdateClientUseCase {

    @Inject FindClientByidRepositoryPort findClientByidRepositoryPort;
    @Inject UpdateClientRepositoryPort updateClientRepositoryPort;

    @Override
    @Transactional
    public Client execute(Long id, UpdateClientCommand command) {
        Client client = findClientByidRepositoryPort.findClientById(id);
        client.update(command.name(), command.phone(), command.adress());
        return updateClientRepositoryPort.update(client);
    }
}
