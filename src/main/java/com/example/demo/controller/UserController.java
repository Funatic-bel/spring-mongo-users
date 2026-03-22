package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return repository.save(user);
    }

    // READ ALL
    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @Valid @RequestBody User user) {
        user.setId(id);
        return repository.save(user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        repository.deleteById(id);
    }

    // SEARCH BY NAME
    @GetMapping("/search/name")
    public List<User> findByName(@RequestParam String name) {
        return repository.findByName(name);
    }

    // SEARCH BY AGE
    @GetMapping("/search/age")
    public List<User> findByAge(@RequestParam int age) {
        return repository.findByAgeGreaterThan(age);
    }
}