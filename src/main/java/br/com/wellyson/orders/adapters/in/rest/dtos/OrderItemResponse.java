package br.com.wellyson.orders.adapters.in.rest.dtos;

import java.math.BigDecimal;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class OrderItemResponse {

    @Schema(description = "ID do produto", examples = {"1"})
    private Long productId;

    @Schema(description = "Quantidade", examples = {"2"})
    private Integer quantity;

    @Schema(description = "Preço unitário", examples = {"99.90"})
    private BigDecimal unitPrice;

    public Long getProductId() {return productId;}
    public void setProductId(Long productId) {this.productId = productId;}

    public Integer getQuantity() {return quantity;}
    public void setQuantity(Integer quantity) {this.quantity = quantity;}

    public BigDecimal getUnitPrice() {return unitPrice;}
    public void setUnitPrice(BigDecimal unitPrice) {this.unitPrice = unitPrice;}
}
