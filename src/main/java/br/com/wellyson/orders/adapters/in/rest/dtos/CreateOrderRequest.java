package br.com.wellyson.orders.adapters.in.rest.dtos;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class CreateOrderRequest {

    @Schema(description = "ID do cliente", examples = {"1"})
    @NotNull(message = "Client ID is required")
    private Long clientId;

    @Schema(description = "Itens do pedido")
    @NotEmpty(message = "Order must have at least one item")
    @Valid
    private List<OrderItemRequest> items;

    public Long getClientId() {return clientId;}
    public void setClientId(Long clientId) {this.clientId = clientId;}

    public List<OrderItemRequest> getItems() {return items;}
    public void setItems(List<OrderItemRequest> items) {this.items = items;}
}
