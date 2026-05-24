package com.codewar.arena.controller;

import com.codewar.arena.common.ApiResponse;
import com.codewar.arena.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public ApiResponse<HealthResponse> health() {
        return ApiResponse.ok(new HealthResponse("UP", "ai-codewar-backend-mvp"));
    }
}
