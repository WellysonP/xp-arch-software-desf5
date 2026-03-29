package br.com.wellyson.clients.adapters.out.persistence.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.wellyson.clients.adapters.out.persistence.entities.ClientEntity;
import br.com.wellyson.clients.adapters.out.persistence.enums.ClientStatusEntity;
import br.com.wellyson.clients.application.ports.out.FindClientsRepositoryPort;
import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.clients.mappers.ClientEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindClientsRepository implements PanacheRepository<ClientEntity>, FindClientsRepositoryPort {

    @Inject ClientEntityMapper clientEntityMapper;

    @Override
    public List<Client> findClients(String name, ClientStatus status) {
        StringBuilder query = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        if (name != null && !name.isBlank()) {
            query.append(" AND name = :name");
            params.put("name", name);
        }

        if (status != null) {
            query.append(" AND status = :status");
            params.put("status", ClientStatusEntity.valueOf(status.name()));
        }

        return list(query.toString(), params)
                .stream()
                .map(clientEntityMapper::toClient)
                .toList();
    }
}
