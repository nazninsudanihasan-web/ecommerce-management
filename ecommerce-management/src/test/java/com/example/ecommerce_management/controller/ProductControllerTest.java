package com.example.ecommerce_management.controller;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.ecommerce_management.dto.ProductRequestDto;
import com.example.ecommerce_management.dto.ProductResponseDto;
import com.example.ecommerce_management.service.ProductService;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    // Sample response object
    private ProductResponseDto getSampleProduct() {

        ProductResponseDto response = new ProductResponseDto();

        response.setProductId(1L);
        response.setProductName("Samsung Galaxy S25");
        response.setDescription("Samsung smartphone");
        response.setPrice(new BigDecimal("75000.00"));
        response.setQuantity(15);
        response.setCategory("Electronics");
        response.setCreatedAt(LocalDateTime.now());

        return response;
    }

    // 1. Test POST - Create Product
    @Test
    void createProductTest() throws Exception {

        when(productService.saveProduct(any(ProductRequestDto.class)))
                .thenReturn(getSampleProduct());

        String requestJson = """
                {
                    "productName": "Samsung Galaxy S25",
                    "description": "Samsung smartphone",
                    "price": 75000.00,
                    "quantity": 15,
                    "category": "Electronics"
                }
                """;

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.productId").value(1))
                .andExpect(jsonPath("$.productName").value("Samsung Galaxy S25"))
                .andExpect(jsonPath("$.price").value(75000.00))
                .andExpect(jsonPath("$.quantity").value(15))
                .andExpect(jsonPath("$.category").value("Electronics"));

        verify(productService, times(1))
                .saveProduct(any(ProductRequestDto.class));
    }

    // 2. Test GET - Get All Products
    @Test
    void getAllProductsTest() throws Exception {

        when(productService.getAllProducts())
                .thenReturn(List.of(getSampleProduct()));

        mockMvc.perform(get("/api/products")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].productId").value(1))
                .andExpect(jsonPath("$[0].productName")
                        .value("Samsung Galaxy S25"));

        verify(productService, times(1)).getAllProducts();
    }

    // 3. Test GET - Get Product By ID
    @Test
    void getProductByIdTest() throws Exception {

        when(productService.getProductById(1L))
                .thenReturn(getSampleProduct());

        mockMvc.perform(get("/api/products/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(1))
                .andExpect(jsonPath("$.productName")
                        .value("Samsung Galaxy S25"));

        verify(productService, times(1)).getProductById(1L);
    }

    // 4. Test PUT - Update Product
    @Test
    void updateProductTest() throws Exception {

        when(productService.updateProduct(
                eq(1L), any(ProductRequestDto.class)))
                .thenReturn(getSampleProduct());

        String requestJson = """
                {
                    "productName": "Samsung Galaxy S25",
                    "description": "Updated Samsung smartphone",
                    "price": 80000.00,
                    "quantity": 20,
                    "category": "Electronics"
                }
                """;

        mockMvc.perform(put("/api/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(1))
                .andExpect(jsonPath("$.productName")
                        .value("Samsung Galaxy S25"));

        verify(productService, times(1))
                .updateProduct(eq(1L), any(ProductRequestDto.class));
    }

    // 5. Test DELETE - Delete Product
    @Test
    void deleteProductTest() throws Exception {

        doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());

        verify(productService, times(1)).deleteProduct(1L);
    }

    // 6. Test POST - Invalid Product Request
    @Test
    void createProductWithInvalidDataTest() throws Exception {

        String requestJson = """
                {
                    "productName": "",
                    "description": "Invalid product",
                    "price": 0,
                    "quantity": -5,
                    "category": ""
                }
                """;

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isBadRequest());

        verify(productService, never())
                .saveProduct(any(ProductRequestDto.class));
    }
}

