package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.ApiResponse;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ApiResponse<List<User>> getUsers() {
        List<User> users = userService.getAllUsers();
        return ApiResponse.success("Users retrieved successfully", users);
    }

    @PostMapping
    public ApiResponse<User> createUser(@RequestBody @Valid User user) {
        User savedUser = userService.saveUser(user);
        return ApiResponse.success("User created successfully", savedUser);
    }

    @PutMapping("/{id}")
    public ApiResponse<User> updateUser(@PathVariable Long id, @RequestBody @Valid User user) {
        User updatedUser = userService.updateUser(id, user);
        return ApiResponse.success("User updated successfully", updatedUser);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ApiResponse.success("User deleted successfully");
    }
}
