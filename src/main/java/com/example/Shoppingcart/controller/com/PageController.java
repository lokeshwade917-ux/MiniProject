package com.example.Shoppingcart.controller.com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Shoppingcart.entity.com.Product;
import com.example.Shoppingcart.repository.com.ProductRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @Autowired
    ProductRepository repo;

    // ✅ PRODUCT PAGE (Protected)
    @GetMapping("/product")
    public String productPage(HttpSession session) {
        if(session.getAttribute("user") == null) {
            return "redirect:/login";
        }	
        return "product";
    }

    // ✅ CART PAGE (Protected + Data)
    @GetMapping("/cart")
    public String cartPage(HttpSession session, Model model) {

        if(session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        List<Product> list = repo.findAll();
        model.addAttribute("products", list);

        return "cart";
    }

    // ✅ SAVE PRODUCT
    @PostMapping("/saveProduct")
    public String save(Product p) {
        repo.save(p);
        return "redirect:/cart";
    }

    // ✅ DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id) {
        if(repo.existsById(id)) {
            repo.deleteById(id);
        }
        return "redirect:/cart";
    }

    // ✅ EDIT
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable long id, Model model) {
        Product p = repo.findById(id).get();
        model.addAttribute("product", p);
        return "editProduct";
    }

    // ✅ UPDATE
    @PostMapping("/updateProduct")
    public String updateProduct(Product p) {
        repo.save(p);
        return "redirect:/cart";
    }
}