package com.healthy.option.api.product_service.repo;

import com.healthy.option.api.product_service.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Products, Integer> {

    Optional<Products> findByProductName(String productInfo);

    List<Products> findByPriceBetween(double fromRange, double toRange);

    List<Products> findByProductNameContainingIgnoreCase(String productName);

}