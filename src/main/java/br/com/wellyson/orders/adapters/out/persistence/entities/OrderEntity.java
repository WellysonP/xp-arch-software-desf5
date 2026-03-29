package br.com.wellyson.orders.adapters.out.persistence.entities;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

import br.com.wellyson.orders.adapters.out.persistence.enums.OrderStatusEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders", schema = "desf5")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_id")
    private Long clientId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItemEntity> items;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private OrderStatusEntity status;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "created_at")
    private ZonedDateTime createdAt;

    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getClientId() {return clientId;}
    public void setClientId(Long clientId) {this.clientId = clientId;}

    public List<OrderItemEntity> getItems() {return items;}
    public void setItems(List<OrderItemEntity> items) {this.items = items;}

    public OrderStatusEntity getStatus() {return status;}
    public void setStatus(OrderStatusEntity status) {this.status = status;}

    public BigDecimal getTotalAmount() {return totalAmount;}
    public void setTotalAmount(BigDecimal totalAmount) {this.totalAmount = totalAmount;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
