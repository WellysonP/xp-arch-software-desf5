package br.com.wellyson.orders.adapters.in.rest.dtos;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import br.com.wellyson.orders.adapters.in.rest.enums.OrderStatusResponse;

public class OrderResponse {

    @Schema(description = "ID do pedido", examples = {"1"})
    private Long id;

    @Schema(description = "ID do cliente", examples = {"1"})
    private Long clientId;

    @Schema(description = "Itens do pedido")
    private List<OrderItemResponse> items;

    @Schema(description = "Status do pedido", examples = {"PENDING"})
    private OrderStatusResponse status;

    @Schema(description = "Valor total do pedido", examples = {"199.80"})
    private BigDecimal totalAmount;

    @Schema(description = "Data de criação do pedido")
    private ZonedDateTime createdAt;

    @Schema(description = "Data de atualização do pedido")
    private ZonedDateTime updatedAt;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getClientId() {return clientId;}
    public void setClientId(Long clientId) {this.clientId = clientId;}

    public List<OrderItemResponse> getItems() {return items;}
    public void setItems(List<OrderItemResponse> items) {this.items = items;}

    public OrderStatusResponse getStatus() {return status;}
    public void setStatus(OrderStatusResponse status) {this.status = status;}

    public BigDecimal getTotalAmount() {return totalAmount;}
    public void setTotalAmount(BigDecimal totalAmount) {this.totalAmount = totalAmount;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
