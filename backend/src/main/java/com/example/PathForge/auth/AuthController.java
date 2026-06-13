package com.example.PathForge.auth;

import com.example.PathForge.dto.ApiResponse;
import com.example.PathForge.dto.LoginRequest;
import com.example.PathForge.dto.SignupRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ApiResponse signup(
            @RequestBody SignupRequest request) {

        return authService.signup(request);
    }
        @PostMapping("/login")
    public ApiResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
}
}