package com.example.mobilebackend.controller;

import com.example.mobilebackend.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUser(@PathVariable Long id) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("name", "John Doe");
        user.put("email", "john.doe@example.com");
        
        return ResponseEntity.ok(ApiResponse.success("User retrieved successfully", user));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> createUser(@RequestBody Map<String, String> userData) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", 1L);
        user.put("name", userData.get("name"));
        user.put("email", userData.get("email"));
        
        return ResponseEntity.ok(ApiResponse.success("User created successfully", user));
    }
}
