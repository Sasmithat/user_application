package com.simple.user_application.controller;
import com.simple.user_application.model.User;

import com.simple.user_application.repository.UserRepository;

import org.springframework.beans.factory.annotation. Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class UserController {

    @Autowired
    private UserRepository userRepository;
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "index";
    }
    @PostMapping("/add")
    public String addUser(@RequestParam String name) {
        User user = new User(name);
        userRepository.save(user);
        return "redirect:/";
    }
    

}