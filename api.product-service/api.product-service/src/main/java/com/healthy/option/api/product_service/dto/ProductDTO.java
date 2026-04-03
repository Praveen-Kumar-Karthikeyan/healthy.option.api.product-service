package com.healthy.option.api.product_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Integer productId;
    private String productInfo;
    private Double unitPrice;
    private Integer quantity;
    private Integer categoryId;
}
