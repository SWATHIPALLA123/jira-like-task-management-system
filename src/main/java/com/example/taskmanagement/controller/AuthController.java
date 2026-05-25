package com.example.taskmanagement.controller;

import com.example.taskmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login() {

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login successful", "JWT TOKEN")
        );
    }
}