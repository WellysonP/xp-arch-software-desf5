package br.com.wellyson.products.adapters.in.rest.dtos;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import br.com.wellyson.products.adapters.in.rest.enums.ProductStatusResponse;

public class ProductResponse {

    @Schema(description = "ID do produto", examples = {"1"})
    private Long id;

    @Schema(description = "Título do produto", examples = {"Tênis Nike Air Max"})
    private String title;

    @Schema(description = "Descrição do produto")
    private String description;

    @Schema(description = "Categoria do produto", examples = {"Calçados"})
    private String category;

    @Schema(description = "Preço do produto", examples = {"199.90"})
    private BigDecimal price;

    @Schema(description = "Percentual de desconto", examples = {"10.00"})
    private BigDecimal discountPercentage;

    @Schema(description = "Marca do produto", examples = {"Nike"})
    private String brand;

    @Schema(description = "Estoque disponível", examples = {"50"})
    private Integer stock;

    @Schema(description = "SKU do produto", examples = {"NK-AIR-001"})
    private String sku;

    @Schema(description = "Status do produto", examples = {"ATIVO"})
    private ProductStatusResponse status;

    @Schema(description = "Data de criação do produto")
    private ZonedDateTime createdAt;

    @Schema(description = "Data de atualização do produto")
    private ZonedDateTime updatedAt;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}

    public BigDecimal getPrice() {return price;}
    public void setPrice(BigDecimal price) {this.price = price;}

    public BigDecimal getDiscountPercentage() {return discountPercentage;}
    public void setDiscountPercentage(BigDecimal discountPercentage) {this.discountPercentage = discountPercentage;}

    public String getBrand() {return brand;}
    public void setBrand(String brand) {this.brand = brand;}

    public Integer getStock() {return stock;}
    public void setStock(Integer stock) {this.stock = stock;}

    public String getSku() {return sku;}
    public void setSku(String sku) {this.sku = sku;}

    public ProductStatusResponse getStatus() {return status;}
    public void setStatus(ProductStatusResponse status) {this.status = status;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
