package br.com.wellyson.clients.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.clients.adapters.in.rest.dtos.ClientResponse;
import br.com.wellyson.clients.domain.models.Client;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClientDtoMapper {
    ClientResponse toDTO(Client client);
}
