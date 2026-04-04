package com.healthy.option.api.product_service.service;

import com.healthy.option.api.product_service.dto.ProductDTO;
import com.healthy.option.api.product_service.entity.Products;
import com.healthy.option.api.product_service.exception.ProductNotFoundException;
import com.healthy.option.api.product_service.repo.ProductRepo;
import com.healthy.option.api.product_service.utility.CommonUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.healthy.option.api.product_service.utility.CommonUtility.convertToDTO;
import static com.healthy.option.api.product_service.utility.CommonUtility.convertToEntity;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    public ProductDTO saveProductInfo(ProductDTO productDTO) {
        return convertToDTO(productRepo.save(convertToEntity(productDTO)));
    }

    public List<ProductDTO> saveProductInfo(List<ProductDTO> productList) {
        return productRepo
                .saveAll(productList.stream().map(CommonUtility::convertToEntity).toList())
                .stream()
                .map(CommonUtility::convertToDTO).toList();
    }

    public List<ProductDTO> getAllProductInfo() {
        return productRepo.findAll().stream().map(CommonUtility::convertToDTO).toList();
    }

    public ProductDTO updateProductInfo(ProductDTO productDTO) {
        return convertToDTO(productRepo.save(convertToEntity(productDTO)));
    }

    public ProductDTO getProductById(int productId) {
        Optional<Products> optionalProducts = productRepo.findById(productId);
        return optionalProducts.isPresent()
                ? convertToDTO(optionalProducts.get())
                : new ProductDTO();
    }

    public String deleteProduct(int productId) {
        productRepo.deleteById(productId);
        return productRepo.existsById(productId)
                ? "Product deletion Failed with an id as " + productId + " Try Again"
                : "Product deletion Successful with an id as " + productId;
    }

    public ProductDTO getProductByName(String productName) {
        Optional<Products> optionalProducts = productRepo.findByProductName(productName);
        return optionalProducts.isPresent()
                ? convertToDTO(optionalProducts.get())
                : new ProductDTO();
    }

    public List<ProductDTO> getProductByPriceRange(double fromRange, double toRange) {
        if (toRange > fromRange)
            throw new ProductNotFoundException("Invalid Range between from " + fromRange + " to " + toRange);
        return productRepo.findByPriceBetween(fromRange, toRange)
                .stream()
                .map(CommonUtility::convertToDTO)
                .toList();
    }

    public List<ProductDTO> getProductDetailsDynamically(String productName) {
        if (productName == null)
            throw new ProductNotFoundException("Product Name should Not be Null");
        return productRepo.findByProductNameContainingIgnoreCase(productName)
                .stream()
                .map(CommonUtility::convertToDTO)
                .toList();
    }
}