package com.codewar.arena.controller;

import com.codewar.arena.common.ApiResponse;
import com.codewar.arena.dto.arena.ArenaMatchCreateRequest;
import com.codewar.arena.dto.arena.ArenaMatchDetailResponse;
import com.codewar.arena.dto.arena.ArenaMatchSummaryResponse;
import com.codewar.arena.security.JwtUserPrincipal;
import com.codewar.arena.service.ArenaMatchService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/arena/matches")
public class ArenaMatchController {
    private final ArenaMatchService arenaMatchService;

    public ArenaMatchController(ArenaMatchService arenaMatchService) {
        this.arenaMatchService = arenaMatchService;
    }

    @PostMapping
    public ApiResponse<ArenaMatchDetailResponse> create(Authentication authentication,
                                                        @Valid @RequestBody ArenaMatchCreateRequest request) {
        return ApiResponse.ok("Match saved", arenaMatchService.create(currentUser(authentication), request));
    }

    @GetMapping
    public ApiResponse<List<ArenaMatchSummaryResponse>> listMine(Authentication authentication) {
        return ApiResponse.ok(arenaMatchService.listMine(currentUser(authentication)));
    }

    @GetMapping("/{id}")
    public ApiResponse<ArenaMatchDetailResponse> getMineById(Authentication authentication, @PathVariable Long id) {
        return ApiResponse.ok(arenaMatchService.getMineById(currentUser(authentication), id));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(Authentication authentication, @PathVariable Long id) {
        arenaMatchService.delete(currentUser(authentication), id);
        return ApiResponse.ok("Match deleted", null);
    }

    private JwtUserPrincipal currentUser(Authentication authentication) {
        return (JwtUserPrincipal) authentication.getPrincipal();
    }
}
