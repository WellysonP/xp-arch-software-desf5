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
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindClientsRepository implements PanacheRepository<ClientEntity>, FindClientsRepositoryPort {

    @Inject ClientEntityMapper clientEntityMapper;

    @Override
    public PageResult<Client> findClients(String name, ClientStatus status, PageRequest pageRequest) {
        StringBuilder query = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        if (name != null && !name.isBlank()) {
            query.append(" AND lower(name) LIKE :name");
            params.put("name", "%" + name.toLowerCase() + "%");
        }

        if (status != null) {
            query.append(" AND status = :status");
            params.put("status", ClientStatusEntity.valueOf(status.name()));
        }

        List<Client> content = find(query.toString(), params)
                .page(pageRequest.page(), pageRequest.size())
                .list()
                .stream()
                .map(clientEntityMapper::toClient)
                .toList();

        long total = count(query.toString(), params);

        return new PageResult<>(content, total);
    }
}
