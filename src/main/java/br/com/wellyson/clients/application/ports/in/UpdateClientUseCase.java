package br.com.wellyson.clients.application.ports.in;

import br.com.wellyson.clients.application.commands.UpdateClientCommand;
import br.com.wellyson.clients.domain.models.Client;

public interface UpdateClientUseCase {
    Client execute(Long id, UpdateClientCommand command);
}
