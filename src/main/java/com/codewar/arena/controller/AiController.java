package com.codewar.arena.controller;

import com.codewar.arena.common.ApiResponse;
import com.codewar.arena.dto.ai.AiGenerateStrategyRequest;
import com.codewar.arena.dto.ai.AiGenerateStrategyResponse;
import com.codewar.arena.service.AiStrategyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final AiStrategyService aiStrategyService;

    public AiController(AiStrategyService aiStrategyService) {
        this.aiStrategyService = aiStrategyService;
    }

    @PostMapping("/generate-strategy")
    public ApiResponse<AiGenerateStrategyResponse> generateStrategy(@Valid @RequestBody AiGenerateStrategyRequest request) {
        return ApiResponse.ok(aiStrategyService.generateStrategy(request));
    }
}
