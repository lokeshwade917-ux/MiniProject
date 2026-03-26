package com.example.Shoppingcart.controller.com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Shoppingcart.entity.com.User;
import com.example.Shoppingcart.repository.com.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    UserRepository repo;

    @GetMapping("/register")
    public String registerPage()
    {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(User user)
    {
        repo.save(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage()
    {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(User user, HttpSession session, Model model)
    {

        User dbUser =  repo.findByUsername(user.getUsername());

        if(dbUser != null && dbUser.getPassword().equals(user.getPassword()))
        {
            session.setAttribute("user", dbUser);

            return "redirect:/product";
        }

        model.addAttribute("error", "Invalid Username or Password");

        return "redirect:/login";
    }

}