package br.com.wellyson.clients.application.ports.out;

import br.com.wellyson.clients.domain.models.Client;

public interface UpdateClientRepositoryPort {
    Client update(Client client);
}
