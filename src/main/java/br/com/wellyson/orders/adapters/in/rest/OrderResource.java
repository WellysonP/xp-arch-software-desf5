package br.com.wellyson.orders.adapters.in.rest;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import br.com.wellyson.orders.adapters.in.rest.dtos.CreateOrderRequest;
import br.com.wellyson.orders.adapters.in.rest.dtos.OrderResponse;
import br.com.wellyson.orders.application.ports.in.CancelOrderUseCase;
import br.com.wellyson.orders.application.ports.in.CreateOrderUseCase;
import br.com.wellyson.orders.application.ports.in.FindOrderByIdUseCase;
import br.com.wellyson.orders.application.ports.in.FindOrdersUseCase;
import br.com.wellyson.orders.domain.enums.OrderStatus;
import br.com.wellyson.orders.domain.models.Order;
import br.com.wellyson.orders.mappers.OrderCommandMapper;
import br.com.wellyson.orders.mappers.OrderDtoMapper;
import br.com.wellyson.shared.dtos.ErrorResponse;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import br.com.wellyson.shared.dtos.PagedResponseDTO;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Orders")
public class OrderResource {

    @Inject CreateOrderUseCase createOrderUseCase;
    @Inject FindOrdersUseCase findOrdersUseCase;
    @Inject FindOrderByIdUseCase findOrderByIdUseCase;
    @Inject CancelOrderUseCase cancelOrderUseCase;
    @Inject OrderCommandMapper orderCommandMapper;
    @Inject OrderDtoMapper orderDtoMapper;

    @POST
    @Path("/order")
    @Operation(summary = "Criar pedido")
    @APIResponse(responseCode = "201", description = "Pedido criado com sucesso",
            content = @Content(schema = @Schema(implementation = OrderResponse.class)))
    @APIResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "422", description = "Violação de constraint",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response create(@Valid CreateOrderRequest request) {
        Order order = createOrderUseCase.execute(orderCommandMapper.toCreateCommand(request));
        return Response.status(Response.Status.CREATED).entity(orderDtoMapper.toDTO(order)).build();
    }

    @GET
    @Path("/orders")
    @Operation(summary = "Listar pedidos com filtros e paginação opcionais")
    @APIResponse(responseCode = "200", description = "Lista paginada de pedidos")
    public Response findOrders(
            @QueryParam("clientId") Long clientId,
            @QueryParam("status") OrderStatus status,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {
        PageResult<Order> result = findOrdersUseCase.execute(clientId, status, new PageRequest(page, size));
        List<OrderResponse> content = result.content().stream().map(orderDtoMapper::toDTO).toList();
        return Response.ok(new PagedResponseDTO<>(content, page, size, result.total())).build();
    }

    @GET
    @Path("/order/{id}")
    @Operation(summary = "Buscar pedido por ID")
    @APIResponse(responseCode = "200", description = "Pedido encontrado",
            content = @Content(schema = @Schema(implementation = OrderResponse.class)))
    @APIResponse(responseCode = "404", description = "Pedido não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response findById(@PathParam("id") Long id) {
        return Response.ok(orderDtoMapper.toDTO(findOrderByIdUseCase.execute(id))).build();
    }

    @DELETE
    @Path("/order/{id}")
    @Operation(summary = "Cancelar pedido")
    @APIResponse(responseCode = "204", description = "Pedido cancelado com sucesso")
    @APIResponse(responseCode = "404", description = "Pedido não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "422", description = "Pedido não pode ser cancelado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response cancel(@PathParam("id") Long id) {
        cancelOrderUseCase.execute(id);
        return Response.noContent().build();
    }
}
