package com.example.Shoppingcart.repository.com;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Shoppingcart.entity.com.User;

import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer> {
	User findByUsername(String username);
}
