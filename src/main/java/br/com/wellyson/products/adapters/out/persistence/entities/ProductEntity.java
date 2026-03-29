package br.com.wellyson.products.adapters.out.persistence.entities;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

import br.com.wellyson.products.adapters.out.persistence.enums.ProductStatusEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products", schema = "desf5")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "category")
    private String category;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "discount_percentage")
    private BigDecimal discountPercentage;

    @Column(name = "brand")
    private String brand;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "sku")
    private String sku;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ProductStatusEntity status;

    @Column(name = "created_at")
    private ZonedDateTime createdAt;

    @Column(name = "updated_at")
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

    public ProductStatusEntity getStatus() {return status;}
    public void setStatus(ProductStatusEntity status) {this.status = status;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
