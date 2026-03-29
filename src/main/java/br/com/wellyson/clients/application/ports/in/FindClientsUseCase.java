package br.com.wellyson.clients.application.ports.in;

import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;

public interface FindClientsUseCase {
    PageResult<Client> execute(String name, ClientStatus status, PageRequest pageRequest);
}
