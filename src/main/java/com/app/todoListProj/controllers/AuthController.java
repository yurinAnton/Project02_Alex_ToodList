package com.app.todoListProj.controllers;

import java.util.ArrayList;
import java.util.List;

import com.app.todoListProj.services.TodoService;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.app.todoListProj.model.TodoItem;


@Controller
@RequestMapping
public class AuthController {
	
	
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html в templates
    }
	
    @GetMapping("/home")
    public String homePage(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            model.addAttribute("username", authentication.getName());
            var authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
            model.addAttribute("roles", authorities);
        }
        return "home";
    }
    
    @GetMapping("/")
    public String index() {
        // можно редиректить на login или на home, если вход не обязателен
        return "login";
    }




}
