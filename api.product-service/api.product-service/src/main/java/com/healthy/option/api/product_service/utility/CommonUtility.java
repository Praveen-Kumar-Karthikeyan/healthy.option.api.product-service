package com.healthy.option.api.product_service.utility;

import com.healthy.option.api.product_service.dto.ProductDTO;
import com.healthy.option.api.product_service.entity.Products;

public class CommonUtility {

    private CommonUtility() {
    }

    public static Products convertToEntity(ProductDTO productDTO) {
        return Products.builder()
                .productName(productDTO.getProductInfo())
                .price(productDTO.getUnitPrice())
                .quantity(productDTO.getQuantity())
                .categoryId(productDTO.getCategoryId())
                .build();
    }

    public static ProductDTO convertToDTO(Products products) {
        return ProductDTO.builder()
                .productId(products.getProductId())
                .productInfo(products.getProductName())
                .unitPrice(products.getPrice())
                .quantity(products.getQuantity())
                .categoryId(products.getCategoryId())
                .build();
    }
}
