package com.example.ecommerce_management.dto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

    private Long productId;

    private String productName;

    private String description;

    private BigDecimal price;

    private Integer quantity;

    private String category;

    private LocalDateTime createdAt;
}
