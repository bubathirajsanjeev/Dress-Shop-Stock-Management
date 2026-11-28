package com.dressshop.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products", uniqueConstraints = @UniqueConstraint(columnNames = "product_code"))
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(name="product_code", nullable=false, unique=true, length=40)
    private String productCode;
    @NotBlank @Column(nullable=false, length=120)
    private String name;
    @Column(length=80)
    private String category;
    @Column(length=30)
    private String size;
    @Column(length=40)
    private String color;
    @NotNull @DecimalMin("0.01") @Column(nullable=false, precision=10, scale=2)
    private BigDecimal sellingPrice;
    @NotNull @Min(0) @Column(nullable=false)
    private Integer stockQuantity;
    @Column(nullable=false)
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Product() {}
    public Product(String productCode, String name, String category, String size, String color, BigDecimal sellingPrice, Integer stockQuantity) {
        this.productCode=productCode; this.name=name; this.category=category; this.size=size; this.color=color; this.sellingPrice=sellingPrice; this.stockQuantity=stockQuantity; this.active=true;
    }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getProductCode(){return productCode;} public void setProductCode(String v){this.productCode=v;}
    public String getName(){return name;} public void setName(String v){this.name=v;}
    public String getCategory(){return category;} public void setCategory(String v){this.category=v;}
    public String getSize(){return size;} public void setSize(String v){this.size=v;}
    public String getColor(){return color;} public void setColor(String v){this.color=v;}
    public BigDecimal getSellingPrice(){return sellingPrice;} public void setSellingPrice(BigDecimal v){this.sellingPrice=v;}
    public Integer getStockQuantity(){return stockQuantity;} public void setStockQuantity(Integer v){this.stockQuantity=v;}
    public boolean isActive(){return active;} public void setActive(boolean v){this.active=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){this.createdAt=v;}
}
