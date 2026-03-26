package com.example.Shoppingcart.repository.com;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Shoppingcart.entity.com.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
