package br.com.wellyson.clients.application.services;

import br.com.wellyson.clients.application.commands.CreateClientCommand;
import br.com.wellyson.clients.application.ports.in.CreateClientUseCase;
import br.com.wellyson.clients.application.ports.out.ClientRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CreateClientService implements CreateClientUseCase {

    @Inject ClientRepositoryPort repositoryPort;

    @Override
    @Transactional
    public Client execute(CreateClientCommand command) {
        Client client = new Client();
        client = client.create(command.name(), command.email(), command.cpf(), command.phone(), command.adress());
        return repositoryPort.save(client);
    }
}