package com.codewar.arena.controller;

import com.codewar.arena.common.ApiResponse;
import com.codewar.arena.dto.strategy.StrategyCreateRequest;
import com.codewar.arena.dto.strategy.StrategyResponse;
import com.codewar.arena.dto.strategy.StrategyUpdateRequest;
import com.codewar.arena.security.JwtUserPrincipal;
import com.codewar.arena.service.StrategyService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/strategies")
public class StrategyController {
    private final StrategyService strategyService;

    public StrategyController(StrategyService strategyService) {
        this.strategyService = strategyService;
    }

    @PostMapping
    public ApiResponse<StrategyResponse> create(Authentication authentication,
                                                @Valid @RequestBody StrategyCreateRequest request) {
        return ApiResponse.ok("Strategy saved", strategyService.create(currentUser(authentication), request));
    }

    @GetMapping
    public ApiResponse<List<StrategyResponse>> listMine(Authentication authentication) {
        return ApiResponse.ok(strategyService.listMine(currentUser(authentication)));
    }

    @GetMapping("/latest")
    public ApiResponse<StrategyResponse> latestMine(Authentication authentication) {
        return ApiResponse.ok(strategyService.latestMine(currentUser(authentication)));
    }

    @GetMapping("/{id}")
    public ApiResponse<StrategyResponse> getMineById(Authentication authentication, @PathVariable Long id) {
        return ApiResponse.ok(strategyService.getMineById(currentUser(authentication), id));
    }

    @PutMapping("/{id}")
    public ApiResponse<StrategyResponse> update(Authentication authentication,
                                                @PathVariable Long id,
                                                @Valid @RequestBody StrategyUpdateRequest request) {
        return ApiResponse.ok("Strategy updated", strategyService.update(currentUser(authentication), id, request));
    }

    @PatchMapping("/{id}/default")
    public ApiResponse<StrategyResponse> setDefault(Authentication authentication, @PathVariable Long id) {
        return ApiResponse.ok("Default strategy updated", strategyService.setDefault(currentUser(authentication), id));
    }

    @PostMapping("/{id}/duplicate")
    public ApiResponse<StrategyResponse> duplicate(Authentication authentication, @PathVariable Long id) {
        return ApiResponse.ok("Strategy duplicated", strategyService.duplicate(currentUser(authentication), id));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(Authentication authentication, @PathVariable Long id) {
        strategyService.delete(currentUser(authentication), id);
        return ApiResponse.ok("Strategy deleted", null);
    }

    private JwtUserPrincipal currentUser(Authentication authentication) {
        return (JwtUserPrincipal) authentication.getPrincipal();
    }
}
