package br.com.wellyson.clients.adapters.in.rest;

import br.com.wellyson.clients.adapters.in.rest.dtos.CreateClientRequest;
import br.com.wellyson.clients.adapters.in.rest.dtos.ClientResponse;
import br.com.wellyson.clients.application.commands.CreateClientCommand;
import br.com.wellyson.clients.application.ports.in.CreateClientUseCase;
import br.com.wellyson.clients.application.ports.in.DeactivateClientUseCase;
import br.com.wellyson.clients.application.ports.in.FindClientsUseCase;
import br.com.wellyson.clients.application.ports.in.FindclientByIdUseCase;
import br.com.wellyson.clients.application.ports.in.UpdateClientUseCase;
import br.com.wellyson.clients.adapters.in.rest.dtos.UpdateClientRequest;
import br.com.wellyson.clients.domain.enums.ClientStatus;
import br.com.wellyson.clients.domain.models.Client;
import br.com.wellyson.clients.mappers.ClientCommandMapper;
import br.com.wellyson.clients.mappers.ClientDtoMapper;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import br.com.wellyson.shared.dtos.ErrorResponse;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import br.com.wellyson.shared.dtos.PagedResponseDTO;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Clients")
public class ClientResource {

    @Inject
    CreateClientUseCase createClientUseCase;
    @Inject
    ClientCommandMapper clientCommandMapper;
    @Inject
    ClientDtoMapper clientDtoMapper;
    @Inject
    FindClientsUseCase findClientsUseCase;
    @Inject
    FindclientByIdUseCase findClientByIdUseCase;
    @Inject
    DeactivateClientUseCase deactivateClientUseCase;
    @Inject
    UpdateClientUseCase updateClientUseCase;

    @POST
    @Path("/client")
    @Operation(summary = "Criar cliente")
    @APIResponse(responseCode = "201", description = "Cliente criado com sucesso",
            content = @Content(schema = @Schema(implementation = ClientResponse.class)))
    @APIResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "422", description = "Violação de constraint",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response create(@Valid CreateClientRequest request) {
        CreateClientCommand command = clientCommandMapper.create(request);
        Client client = createClientUseCase.execute(command);
        ClientResponse response = clientDtoMapper.toDTO(client);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/clients")
    @Operation(summary = "Listar clientes com filtros e paginação opcionais")
    @APIResponse(responseCode = "200", description = "Lista paginada de clientes")
    public Response findClients(
            @QueryParam("name") String name,
            @QueryParam("status") ClientStatus status,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {
        PageResult<Client> result = findClientsUseCase.execute(name, status, new PageRequest(page, size));
        List<ClientResponse> content = result.content().stream().map(clientDtoMapper::toDTO).toList();
        return Response.ok(new PagedResponseDTO<>(content, page, size, result.total())).build();
    }

    @GET
    @Path("/client/{id}")
    @Operation(summary = "Buscar cliente por ID")
    @APIResponse(responseCode = "200", description = "Cliente encontrado",
            content = @Content(schema = @Schema(implementation = ClientResponse.class)))
    @APIResponse(responseCode = "404", description = "Cliente não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response findById(@PathParam("id") Long id) {
        Client client = findClientByIdUseCase.execute(id);
        return Response.ok(client).build();
    }

    @PATCH
    @Path("/client/{id}")
    @Operation(summary = "Atualizar cliente")
    @APIResponse(responseCode = "200", description = "Cliente atualizado com sucesso",
            content = @Content(schema = @Schema(implementation = ClientResponse.class)))
    @APIResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "404", description = "Cliente não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response update(@PathParam("id") Long id, @Valid UpdateClientRequest request) {
        Client client = updateClientUseCase.execute(id, clientCommandMapper.update(request));
        return Response.ok(clientDtoMapper.toDTO(client)).build();
    }

    @DELETE
    @Path("/client/{id}")
    @Operation(summary = "Desativar cliente")
    @APIResponse(responseCode = "204", description = "Cliente desativado com sucesso")
    @APIResponse(responseCode = "404", description = "Cliente não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response deactivate(@PathParam("id") Long id) {
        deactivateClientUseCase.execute(id);
        return Response.noContent().build();
    }
}
