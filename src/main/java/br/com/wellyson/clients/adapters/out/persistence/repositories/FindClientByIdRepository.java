package br.com.wellyson.clients.adapters.out.persistence.repositories;

import br.com.wellyson.clients.adapters.out.persistence.entities.ClientEntity;
import br.com.wellyson.clients.application.ports.out.FindClientByidRepositoryPort;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.clients.mappers.ClientEntityMapper;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindClientByIdRepository implements PanacheRepository<ClientEntity>, FindClientByidRepositoryPort {
    
    @Inject ClientEntityMapper clientEntityMapper;
    
    @Override
    public Client findClientById(Long id) {
        return clientEntityMapper.toClient(findById(id));
    }
}
