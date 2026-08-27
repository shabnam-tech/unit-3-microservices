package com.example.productservice.service;

import com.example.productservice.dto.ProductRequest;
import com.example.productservice.dto.ProductResponse;

import java.math.BigDecimal;
import java.util.List;

/**
 * APPLICATION / DOMAIN LAYER.
 * Defines the business operations available for Products, independent of
 * how they are exposed (REST) or persisted (JPA).
 */
public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    ProductResponse getProductById(Long id);

    List<ProductResponse> getAllProducts();

    List<ProductResponse> searchByName(String name);

    List<ProductResponse> getByCategory(String category);

    List<ProductResponse> getByPriceRange(BigDecimal min, BigDecimal max);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse adjustStock(Long id, int delta);

    void deleteProduct(Long id);
}
