package br.com.wellyson.products.domain.models;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

import br.com.wellyson.products.domain.enums.ProductStatus;

public class Product {
    private Long id;
    private String title;
    private String description;
    private String category;
    private BigDecimal price;
    private BigDecimal discountPercentage;
    private String brand;
    private Integer stock;
    private String sku;
    private ProductStatus status;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public Product() {}

    public Product create(String title, String description, String category, BigDecimal price,
            BigDecimal discountPercentage, String brand, Integer stock, String sku) {
        validate(title, category, price);
        Product product = new Product();
        product.title = title;
        product.description = description;
        product.category = category;
        product.price = price;
        product.discountPercentage = discountPercentage;
        product.brand = brand;
        product.stock = stock;
        product.sku = sku;
        product.status = ProductStatus.ATIVO;
        product.createdAt = ZonedDateTime.now();
        product.updatedAt = ZonedDateTime.now();
        return product;
    }

    public void deactivate() {
        this.status = ProductStatus.INATIVO;
        this.updatedAt = ZonedDateTime.now();
    }

    public void update(String title, String description, String category, BigDecimal price,
            BigDecimal discountPercentage, String brand, Integer stock) {
        validate(title, category, price);
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.discountPercentage = discountPercentage;
        this.brand = brand;
        this.stock = stock;
        this.updatedAt = ZonedDateTime.now();
    }

    private void validate(String title, String category, BigDecimal price) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço é obrigatório e deve ser maior ou igual a zero");
        }
    }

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

    public ProductStatus getStatus() {return status;}
    public void setStatus(ProductStatus status) {this.status = status;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
