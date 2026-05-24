package com.codewar.arena.controller;

import com.codewar.arena.common.ApiResponse;
import com.codewar.arena.dto.AuthResponse;
import com.codewar.arena.dto.LoginRequest;
import com.codewar.arena.dto.RegisterRequest;
import com.codewar.arena.dto.UserProfileResponse;
import com.codewar.arena.security.JwtUserPrincipal;
import com.codewar.arena.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.ok("Register success", authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok("Login success", authService.login(request));
    }

    @PostMapping("/guest")
    public ApiResponse<AuthResponse> guestLogin() {
        return ApiResponse.ok("Guest login success", authService.guestLogin());
    }

    @GetMapping("/me")
    public ApiResponse<UserProfileResponse> me(Authentication authentication) {
        JwtUserPrincipal principal = (JwtUserPrincipal) authentication.getPrincipal();
        return ApiResponse.ok(authService.me(principal));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        // JWT is stateless. Frontend only needs to remove the local token.
        return ApiResponse.ok("Logout success", null);
    }
}
