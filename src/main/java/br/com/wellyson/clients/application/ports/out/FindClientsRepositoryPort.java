package br.com.wellyson.clients.application.ports.out;

import java.util.List;

import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;

public interface FindClientsRepositoryPort {
    List<Client> findClients(String name, ClientStatus status);
}
