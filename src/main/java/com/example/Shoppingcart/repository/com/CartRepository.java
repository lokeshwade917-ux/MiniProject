package com.example.Shoppingcart.repository.com;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Shoppingcart.entity.com.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long>{

}
