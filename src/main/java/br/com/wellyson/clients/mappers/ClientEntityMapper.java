package br.com.wellyson.clients.mappers;

import br.com.wellyson.clients.adapters.out.persistence.entities.ClientEntity;
import br.com.wellyson.clients.domain.models.Client;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClientEntityMapper {

    Client toClient(ClientEntity entity);

    ClientEntity toEntity(Client client);
}
