package br.com.wellyson.clients.application.ports.in;

import br.com.wellyson.clients.domain.models.Client;

public interface FindclientByIdUseCase {
    Client execute(Long id);
}
