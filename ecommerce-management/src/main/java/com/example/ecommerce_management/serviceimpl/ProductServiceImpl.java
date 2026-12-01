package com.example.ecommerce_management.serviceimpl;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce_management.dto.ProductRequestDto;
import com.example.ecommerce_management.dto.ProductResponseDto;
import com.example.ecommerce_management.entity.Product;
import com.example.ecommerce_management.respository.ProductRepository;
import com.example.ecommerce_management.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Convert Entity to Response DTO
    private ProductResponseDto mapToResponse(Product product) {

        ProductResponseDto response = new ProductResponseDto();

        response.setProductId(product.getProductId());
        response.setProductName(product.getProductName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());
        response.setCategory(product.getCategory());
        response.setCreatedAt(product.getCreatedAt());

        return response;
    }

    // Convert Request DTO to Entity
    private Product mapToEntity(ProductRequestDto request) {

        Product product = new Product();

        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(request.getCategory());

        return product;
    }

    @Override
    public ProductResponseDto saveProduct(ProductRequestDto request) {

        Product product = mapToEntity(request);

        product.setCreatedAt(LocalDateTime.now());

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found with ID: " + id));

        return mapToResponse(product);
    }

    @Override
    public ProductResponseDto updateProduct(
            Long id, ProductRequestDto request) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found with ID: " + id));

        existingProduct.setProductName(request.getProductName());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setQuantity(request.getQuantity());
        existingProduct.setCategory(request.getCategory());

        Product updatedProduct = productRepository.save(existingProduct);

        return mapToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found with ID: " + id));

        productRepository.delete(product);
    }
}
