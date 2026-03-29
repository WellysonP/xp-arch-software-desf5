package br.com.wellyson.clients.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import br.com.wellyson.clients.adapters.in.rest.dtos.CreateClientRequest;
import br.com.wellyson.clients.adapters.in.rest.dtos.UpdateClientRequest;
import br.com.wellyson.clients.application.commands.CreateClientCommand;
import br.com.wellyson.clients.application.commands.UpdateClientCommand;

@Mapper(componentModel = "jakarta",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClientCommandMapper {

    CreateClientCommand create(CreateClientRequest request);

    UpdateClientCommand update(UpdateClientRequest request);
}
