package br.com.wellyson.products.adapters.in.rest.dtos;

import java.math.BigDecimal;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CreateProductRequest {

    @Schema(description = "Título do produto", examples = {"Tênis Nike Air Max"})
    @NotBlank(message = "Título é obrigatório")
    private String title;

    @Schema(description = "Descrição do produto", examples = {"Tênis Nike Air Max 270 - Cor preta e branca"})
    private String description;

    @Schema(description = "Categoria do produto", examples = {"Calçados"})
    @NotBlank(message = "Categoria é obrigatória")
    private String category;

    @Schema(description = "Preço do produto", examples = {"199.90"})
    @NotNull(message = "Preço é obrigatório")
    @PositiveOrZero(message = "Preço deve ser maior ou igual a zero")
    private BigDecimal price;

    @Schema(description = "Percentual de desconto", examples = {"10.00"})
    @PositiveOrZero(message = "Desconto deve ser maior ou igual a zero")
    private BigDecimal discountPercentage;

    @Schema(description = "Marca do produto", examples = {"Nike"})
    private String brand;

    @Schema(description = "Estoque disponível", examples = {"50"})
    @NotNull(message = "Estoque é obrigatório")
    @PositiveOrZero(message = "Estoque deve ser maior ou igual a zero")
    private Integer stock;

    @Schema(description = "SKU do produto", examples = {"NK-AIR-001"})
    @NotBlank(message = "SKU é obrigatório")
    private String sku;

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
}
