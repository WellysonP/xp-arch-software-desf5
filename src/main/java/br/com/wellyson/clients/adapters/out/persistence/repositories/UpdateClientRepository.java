package br.com.wellyson.clients.adapters.out.persistence.repositories;

import br.com.wellyson.clients.adapters.out.persistence.entities.ClientEntity;
import br.com.wellyson.clients.application.ports.out.UpdateClientRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.clients.mappers.ClientEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateClientRepository implements PanacheRepository<ClientEntity>, UpdateClientRepositoryPort {

    @Inject ClientEntityMapper clientEntityMapper;

    @Override
    public Client update(Client client) {
        ClientEntity entity = clientEntityMapper.toEntity(client);
        entity = getEntityManager().merge(entity);
        return clientEntityMapper.toClient(entity);
    }
}
