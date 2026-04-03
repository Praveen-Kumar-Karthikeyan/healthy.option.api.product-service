package com.healthy.option.api.product_service.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "products_info")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer productId;
    private String productInfo;
    private Double perUnitPrice;
    private Integer perUnitQuantity;
    private Integer categoryId;
}