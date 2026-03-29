package br.com.wellyson.orders.adapters.in.rest.dtos;

import java.math.BigDecimal;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class OrderItemRequest {

    @Schema(description = "ID do produto", examples = {"1"})
    @NotNull(message = "Product ID is required")
    private Long productId;

    @Schema(description = "Quantidade", examples = {"2"})
    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be greater than zero")
    private Integer quantity;

    @Schema(description = "Preço unitário", examples = {"99.90"})
    @NotNull(message = "Unit price is required")
    @PositiveOrZero(message = "Unit price must be greater than or equal to zero")
    private BigDecimal unitPrice;

    public Long getProductId() {return productId;}
    public void setProductId(Long productId) {this.productId = productId;}

    public Integer getQuantity() {return quantity;}
    public void setQuantity(Integer quantity) {this.quantity = quantity;}

    public BigDecimal getUnitPrice() {return unitPrice;}
    public void setUnitPrice(BigDecimal unitPrice) {this.unitPrice = unitPrice;}
}
