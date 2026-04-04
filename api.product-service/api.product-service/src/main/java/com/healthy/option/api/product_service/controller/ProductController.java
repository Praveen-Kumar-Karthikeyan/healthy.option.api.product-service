package com.healthy.option.api.product_service.controller;

import com.healthy.option.api.product_service.dto.ProductDTO;
import com.healthy.option.api.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/save-product")
    public ResponseEntity<ProductDTO> saveProductInfo(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(productService.saveProductInfo(productDTO));
    }

    @PostMapping("/save-product-list")
    public ResponseEntity<List<ProductDTO>> saveProductInfo(@RequestBody List<ProductDTO> productList) {
        return ResponseEntity.ok(productService.saveProductInfo(productList));
    }

    @GetMapping("/get-all-products")
    public ResponseEntity<List<ProductDTO>> getAllProductInfo() {
        return ResponseEntity.ok(productService.getAllProductInfo());
    }

    @PutMapping("/update-product-info")
    public ResponseEntity<ProductDTO> updateProductInfo(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(productService.updateProductInfo(productDTO));
    }

    @GetMapping("/get-product-by-id/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable(name = "id") int productId) {
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    @GetMapping("/get-product-by-name/{name}")
    public ResponseEntity<ProductDTO> getProductByName(@PathVariable(name = "name") String productName) {
        return ResponseEntity.ok(productService.getProductByName(productName));
    }

    @GetMapping("/get-product-by-price-range")
    public ResponseEntity<List<ProductDTO>> getProductByPriceRange(@RequestParam(name = "from") double fromRange,
                                                                   @RequestParam(name = "to") double toRange) {
        return ResponseEntity.ok(productService.getProductByPriceRange(fromRange, toRange));
    }

    @DeleteMapping("/delete-product/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int productId) {
        return ResponseEntity.ok(productService.deleteProduct(productId));
    }

    @GetMapping("/get-product-list/{productName}")
    public ResponseEntity<List<ProductDTO>> getProductDetailsDynamically(
            @PathVariable("productName") String productName) {
        return ResponseEntity.ok(productService.getProductDetailsDynamically(productName));
    }
}
