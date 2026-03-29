package br.com.wellyson.clients.application.ports.in;

import java.util.List;

import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;

public interface FindClientsUseCase {
    List<Client> execute(String name, ClientStatus status);
}
