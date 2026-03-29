package br.com.wellyson.orders.domain.models;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

import br.com.wellyson.orders.domain.enums.OrderStatus;

public class Order {
    private Long id;
    private Long clientId;
    private List<OrderItem> items;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public Order() {}

    public Order create(Long clientId, List<OrderItem> items) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        Order order = new Order();
        order.clientId = clientId;
        order.items = items;
        order.status = OrderStatus.PENDING;
        order.totalAmount = calcTotal(items);
        order.createdAt = ZonedDateTime.now();
        order.updatedAt = ZonedDateTime.now();
        return order;
    }

    public void confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalArgumentException("Only PENDING orders can be confirmed");
        }
        this.status = OrderStatus.CONFIRMED;
        this.updatedAt = ZonedDateTime.now();
    }

    public void cancel() {
        if (this.status == OrderStatus.CANCELLED) {
            throw new IllegalArgumentException("Order is already cancelled");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = ZonedDateTime.now();
    }

    private BigDecimal calcTotal(List<OrderItem> items) {
        return items.stream()
                .map(OrderItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getClientId() {return clientId;}
    public void setClientId(Long clientId) {this.clientId = clientId;}

    public List<OrderItem> getItems() {return items;}
    public void setItems(List<OrderItem> items) {this.items = items;}

    public OrderStatus getStatus() {return status;}
    public void setStatus(OrderStatus status) {this.status = status;}

    public BigDecimal getTotalAmount() {return totalAmount;}
    public void setTotalAmount(BigDecimal totalAmount) {this.totalAmount = totalAmount;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
