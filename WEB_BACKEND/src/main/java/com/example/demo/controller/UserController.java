package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepo;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepo userRepository;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
//        if (userRepository.existsByEmail(user.)) {
//            return "Email already registered!";
//        }
    	System.out.println("data"+user);
        userRepository.save(user);
        return "Signup successful!";
    }
}

