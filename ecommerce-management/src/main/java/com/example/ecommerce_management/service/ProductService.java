package com.example.ecommerce_management.service;



import java.util.List;

import com.example.ecommerce_management.dto.ProductRequestDto;
import com.example.ecommerce_management.dto.ProductResponseDto;

public interface ProductService {

    ProductResponseDto saveProduct(ProductRequestDto productRequestDto);

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto);

    void deleteProduct(Long id);
}


