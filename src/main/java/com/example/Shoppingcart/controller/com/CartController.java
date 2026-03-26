package com.example.Shoppingcart.controller.com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Shoppingcart.entity.com.CartItem;
import com.example.Shoppingcart.entity.com.Product;
import com.example.Shoppingcart.repository.com.CartRepository;
import com.example.Shoppingcart.repository.com.ProductRepository;


@Controller
@RequestMapping("/cartpage")
public class CartController {
	@Autowired
	private ProductRepository repo;
	
	@Autowired
	private CartRepository cartRepo;
	
	@PostMapping("/{productId}")
	public CartItem addtoCart(@PathVariable Long productId)
	{
		Product product=repo.findById(productId).orElse(null);
		
		CartItem item=new CartItem();
		item.setProduct(product);
		item.setQuantity(1);
		
		return cartRepo.save(item);
	}
	
	@GetMapping
	public List<CartItem> getCart()
	{
		return cartRepo.findAll();
	}
	@DeleteMapping("/Delete/{id}")
	public String remove(@PathVariable Long id)
	{
		cartRepo.deleteById(id);
		return "redirect:/cart";
	}
	 @PostMapping("/updateProduct")
	    public String updateProduct(Product p) {
	        repo.save(p);
	        return "redirect:/cart";
	    }
}
