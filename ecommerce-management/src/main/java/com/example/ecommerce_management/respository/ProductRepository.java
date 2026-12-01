package com.example.ecommerce_management.respository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce_management.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

}

