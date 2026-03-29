package br.com.wellyson.clients.application.ports.out;

import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;

public interface FindClientsRepositoryPort {
    PageResult<Client> findClients(String name, ClientStatus status, PageRequest pageRequest);
}
