package com.sid.annrapp.repository;

import com.sid.annrapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByCategory(String category);
    List<Product> findByCategoryId(String categoryId);
    List<Product> findByPriceLessThanEqual(Double price);
    List<Product> findByBrand(String brand);
}