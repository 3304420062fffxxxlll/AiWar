package com.codewar.arena.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.codewar.arena.dto.arena.ArenaMatchCreateRequest;
import com.codewar.arena.dto.arena.ArenaMatchDetailResponse;
import com.codewar.arena.dto.arena.ArenaMatchSummaryResponse;
import com.codewar.arena.entity.ArenaMatch;
import com.codewar.arena.exception.BusinessException;
import com.codewar.arena.mapper.ArenaMatchMapper;
import com.codewar.arena.security.JwtUserPrincipal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ArenaMatchService {
    private static final int MAX_CODE_LENGTH = 120_000;
    private static final int MAX_JSON_LENGTH = 3_000_000;

    private final ArenaMatchMapper arenaMatchMapper;

    public ArenaMatchService(ArenaMatchMapper arenaMatchMapper) {
        this.arenaMatchMapper = arenaMatchMapper;
    }

    @Transactional
    public ArenaMatchDetailResponse create(JwtUserPrincipal principal, ArenaMatchCreateRequest request) {
        ensureRealUser(principal);
        validateRequest(request);

        ArenaMatch match = new ArenaMatch();
        match.setUserId(principal.getId());
        match.setBlueStrategyName(cleanName(request.getBlueStrategyName(), "Blue Strategy"));
        match.setRedStrategyName(cleanName(request.getRedStrategyName(), "Red Strategy"));
        match.setBlueCode(request.getBlueCode());
        match.setRedCode(request.getRedCode());
        match.setWinner(cleanWinner(request.getWinner()));
        match.setEndReason(cleanNullable(request.getEndReason()));
        match.setTotalTicks(safeNonNegative(request.getTotalTicks()));
        match.setMaxTicks(safeNonNegative(request.getMaxTicks()));
        match.setBlueScore(safeNonNegative(request.getBlueScore()));
        match.setRedScore(safeNonNegative(request.getRedScore()));
        match.setBlueEnergy(safeNonNegative(request.getBlueEnergy()));
        match.setRedEnergy(safeNonNegative(request.getRedEnergy()));
        match.setBlueBaseHp(safeNonNegative(request.getBlueBaseHp()));
        match.setRedBaseHp(safeNonNegative(request.getRedBaseHp()));
        match.setBlueWorkers(safeNonNegative(request.getBlueWorkers()));
        match.setBlueSoldiers(safeNonNegative(request.getBlueSoldiers()));
        match.setRedWorkers(safeNonNegative(request.getRedWorkers()));
        match.setRedSoldiers(safeNonNegative(request.getRedSoldiers()));
        match.setReplayJson(request.getReplayJson());
        match.setEventLogJson(request.getEventLogJson());

        arenaMatchMapper.insert(match);
        return toDetail(arenaMatchMapper.selectById(match.getId()));
    }

    public List<ArenaMatchSummaryResponse> listMine(JwtUserPrincipal principal) {
        ensureRealUser(principal);
        return arenaMatchMapper.selectList(new LambdaQueryWrapper<ArenaMatch>()
                        .eq(ArenaMatch::getUserId, principal.getId())
                        .orderByDesc(ArenaMatch::getCreatedAt)
                        .orderByDesc(ArenaMatch::getId))
                .stream()
                .map(this::toSummary)
                .toList();
    }

    public ArenaMatchDetailResponse getMineById(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        return toDetail(requireOwnedMatch(principal.getId(), id));
    }

    @Transactional
    public void delete(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        ArenaMatch match = requireOwnedMatch(principal.getId(), id);
        arenaMatchMapper.deleteById(match.getId());
    }

    private ArenaMatch requireOwnedMatch(Long userId, Long matchId) {
        ArenaMatch match = arenaMatchMapper.selectOne(new LambdaQueryWrapper<ArenaMatch>()
                .eq(ArenaMatch::getId, matchId)
                .eq(ArenaMatch::getUserId, userId)
                .last("LIMIT 1"));
        if (match == null) {
            throw new BusinessException("Match not found.");
        }
        return match;
    }

    private void validateRequest(ArenaMatchCreateRequest request) {
        if (!StringUtils.hasText(request.getBlueCode()) || !request.getBlueCode().contains("function onTick")) {
            throw new BusinessException("Blue strategy code must define function onTick(game).");
        }
        if (!StringUtils.hasText(request.getRedCode()) || !request.getRedCode().contains("function onTick")) {
            throw new BusinessException("Red strategy code must define function onTick(game).");
        }
        if (request.getBlueCode().length() > MAX_CODE_LENGTH || request.getRedCode().length() > MAX_CODE_LENGTH) {
            throw new BusinessException("Strategy code is too long.");
        }
        if (!List.of("blue", "red", "draw").contains(cleanWinner(request.getWinner()))) {
            throw new BusinessException("Winner must be blue, red, or draw.");
        }
        if (request.getReplayJson() == null || request.getReplayJson().length() > MAX_JSON_LENGTH) {
            throw new BusinessException("Replay JSON is too large.");
        }
        if (request.getEventLogJson() == null || request.getEventLogJson().length() > MAX_JSON_LENGTH) {
            throw new BusinessException("Event log JSON is too large.");
        }
    }

    private void ensureRealUser(JwtUserPrincipal principal) {
        if (principal == null || principal.getId() == null || principal.getId() <= 0 || "GUEST".equals(principal.getRole())) {
            throw new BusinessException("Guest users cannot save match records. Please register or log in first.");
        }
    }

    private String cleanName(String value, String fallback) {
        if (!StringUtils.hasText(value)) {
            return fallback;
        }
        String trimmed = value.trim();
        return trimmed.length() > 120 ? trimmed.substring(0, 120) : trimmed;
    }

    private String cleanNullable(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.length() > 255 ? trimmed.substring(0, 255) : trimmed;
    }

    private String cleanWinner(String winner) {
        if (winner == null) {
            return "draw";
        }
        return winner.trim().toLowerCase();
    }

    private Integer safeNonNegative(Integer value) {
        return Math.max(0, value == null ? 0 : value);
    }

    private ArenaMatchSummaryResponse toSummary(ArenaMatch match) {
        ArenaMatchSummaryResponse response = new ArenaMatchSummaryResponse();
        fillSummary(response, match);
        return response;
    }

    private ArenaMatchDetailResponse toDetail(ArenaMatch match) {
        ArenaMatchDetailResponse response = new ArenaMatchDetailResponse();
        fillSummary(response, match);
        response.setBlueCode(match.getBlueCode());
        response.setRedCode(match.getRedCode());
        response.setReplayJson(match.getReplayJson());
        response.setEventLogJson(match.getEventLogJson());
        return response;
    }

    private void fillSummary(ArenaMatchSummaryResponse response, ArenaMatch match) {
        response.setId(match.getId());
        response.setUserId(match.getUserId());
        response.setBlueStrategyName(match.getBlueStrategyName());
        response.setRedStrategyName(match.getRedStrategyName());
        response.setWinner(match.getWinner());
        response.setEndReason(match.getEndReason());
        response.setTotalTicks(match.getTotalTicks());
        response.setMaxTicks(match.getMaxTicks());
        response.setBlueScore(match.getBlueScore());
        response.setRedScore(match.getRedScore());
        response.setBlueEnergy(match.getBlueEnergy());
        response.setRedEnergy(match.getRedEnergy());
        response.setBlueBaseHp(match.getBlueBaseHp());
        response.setRedBaseHp(match.getRedBaseHp());
        response.setBlueWorkers(match.getBlueWorkers());
        response.setBlueSoldiers(match.getBlueSoldiers());
        response.setRedWorkers(match.getRedWorkers());
        response.setRedSoldiers(match.getRedSoldiers());
        response.setCreatedAt(match.getCreatedAt());
        response.setUpdatedAt(match.getUpdatedAt());
    }
}
