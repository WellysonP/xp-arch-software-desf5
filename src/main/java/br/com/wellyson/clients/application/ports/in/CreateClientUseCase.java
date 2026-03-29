package br.com.wellyson.clients.application.ports.in;

import br.com.wellyson.clients.application.commands.CreateClientCommand;
import br.com.wellyson.clients.domain.models.Client;

public interface CreateClientUseCase {
    Client execute(CreateClientCommand command);
}
