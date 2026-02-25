package com.ecommerce.shop.controller;

import com.ecommerce.shop.model.User;
import com.ecommerce.shop.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // POST /users/register — save new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    // GET /users — list all users (optional, for testing)
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
