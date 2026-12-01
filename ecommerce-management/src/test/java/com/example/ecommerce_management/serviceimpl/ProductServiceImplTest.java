package com.example.ecommerce_management.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import com.example.ecommerce_management.dto.ProductRequestDto;
import com.example.ecommerce_management.dto.ProductResponseDto;
import com.example.ecommerce_management.entity.Product;
import com.example.ecommerce_management.respository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductRequestDto request;

    @BeforeEach
    void setUp() {

        product = new Product();
        product.setProductId(1L);
        product.setProductName("Samsung Galaxy S25");
        product.setDescription("Samsung smartphone");
        product.setPrice(new BigDecimal("75000.00"));
        product.setQuantity(15);
        product.setCategory("Electronics");

        request = new ProductRequestDto();
        request.setProductName("Samsung Galaxy S25");
        request.setDescription("Samsung smartphone");
        request.setPrice(new BigDecimal("75000.00"));
        request.setQuantity(15);
        request.setCategory("Electronics");
    }

    // Test 1: Save product
    @Test
    void saveProductTest() {

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> {
                    Product saved = invocation.getArgument(0);
                    saved.setProductId(1L);
                    return saved;
                });

        ProductResponseDto response =
                productService.saveProduct(request);

        assertNotNull(response);
        assertEquals(1L, response.getProductId());
        assertEquals("Samsung Galaxy S25", response.getProductName());
        assertEquals(new BigDecimal("75000.00"), response.getPrice());
        assertNotNull(response.getCreatedAt());

        verify(productRepository, times(1))
                .save(any(Product.class));
    }

    // Test 2: Get all products
    @Test
    void getAllProductsTest() {

        when(productRepository.findAll())
                .thenReturn(List.of(product));

        List<ProductResponseDto> response =
                productService.getAllProducts();

        assertEquals(1, response.size());
        assertEquals("Samsung Galaxy S25",
                response.get(0).getProductName());

        verify(productRepository, times(1)).findAll();
    }

    // Test 3: Get all products when database is empty
    @Test
    void getAllProductsWhenEmptyTest() {

        when(productRepository.findAll())
                .thenReturn(List.of());

        List<ProductResponseDto> response =
                productService.getAllProducts();

        assertTrue(response.isEmpty());
    }

    // Test 4: Get product by ID
    @Test
    void getProductByIdTest() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        ProductResponseDto response =
                productService.getProductById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getProductId());
        assertEquals("Samsung Galaxy S25",
                response.getProductName());

        verify(productRepository).findById(1L);
    }

    // Test 5: Product not found by ID
    @Test
    void getProductByIdNotFoundTest() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> productService.getProductById(99L));

    }

    // Test 6: Update product
    @Test
    void updateProductTest() {

        request.setProductName("Samsung Galaxy S25 Ultra");
        request.setPrice(new BigDecimal("95000.00"));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponseDto response =
                productService.updateProduct(1L, request);

        assertEquals("Samsung Galaxy S25 Ultra",
                response.getProductName());

        assertEquals(new BigDecimal("95000.00"),
                response.getPrice());

        verify(productRepository).save(any(Product.class));
    }

    // Test 7: Update product when ID does not exist
    @Test
    void updateProductNotFoundTest() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> productService.updateProduct(99L, request));

        verify(productRepository, never()).save(any(Product.class));
    }

    // Test 8: Delete product
    @Test
    void deleteProductTest() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository).delete(product);
    }

    // Test 9: Delete product when ID does not exist
    @Test
    void deleteProductNotFoundTest() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> productService.deleteProduct(99L));

        verify(productRepository, never()).delete(any(Product.class));
    }
}
