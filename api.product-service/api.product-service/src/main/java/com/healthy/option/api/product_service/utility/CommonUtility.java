package com.healthy.option.api.product_service.utility;

import com.healthy.option.api.product_service.dto.ProductDTO;
import com.healthy.option.api.product_service.entity.Products;

public class CommonUtility {

    private CommonUtility() {
    }

    public static Products convertToEntity(ProductDTO productDTO) {
        return Products.builder()
                .productInfo(productDTO.getProductInfo())
                .perUnitPrice(productDTO.getUnitPrice())
                .perUnitQuantity(productDTO.getQuantity())
                .categoryId(productDTO.getCategoryId())
                .build();
    }

    public static ProductDTO convertToDTO(Products products) {
        return ProductDTO.builder()
                .productId(products.getProductId())
                .productInfo(products.getProductInfo())
                .unitPrice(products.getPerUnitPrice())
                .quantity(products.getPerUnitQuantity())
                .categoryId(products.getCategoryId())
                .build();
    }
}
