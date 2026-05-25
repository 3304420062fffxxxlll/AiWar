package com.codewar.arena.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.codewar.arena.dto.strategy.StrategyCreateRequest;
import com.codewar.arena.dto.strategy.StrategyResponse;
import com.codewar.arena.dto.strategy.StrategyUpdateRequest;
import com.codewar.arena.entity.Strategy;
import com.codewar.arena.exception.BusinessException;
import com.codewar.arena.mapper.StrategyMapper;
import com.codewar.arena.security.JwtUserPrincipal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class StrategyService {
    private static final int MAX_CODE_LENGTH = 60_000;
    private static final int MAX_NAME_LENGTH = 80;

    private final StrategyMapper strategyMapper;

    public StrategyService(StrategyMapper strategyMapper) {
        this.strategyMapper = strategyMapper;
    }

    @Transactional
    public StrategyResponse create(JwtUserPrincipal principal, StrategyCreateRequest request) {
        ensureRealUser(principal);
        validateCode(request.getCode());

        boolean makeDefault = Boolean.TRUE.equals(request.getIsDefault());
        if (makeDefault) {
            clearDefaultStrategies(principal.getId());
        }

        Strategy strategy = new Strategy();
        strategy.setUserId(principal.getId());
        strategy.setName(cleanName(request.getName()));
        strategy.setDescription(cleanNullable(request.getDescription()));
        strategy.setLanguage(cleanLanguage(request.getLanguage()));
        strategy.setCode(request.getCode());
        strategy.setIsDefault(makeDefault);

        strategyMapper.insert(strategy);
        return toResponse(strategyMapper.selectById(strategy.getId()));
    }

    public List<StrategyResponse> listMine(JwtUserPrincipal principal) {
        ensureRealUser(principal);
        return strategyMapper.selectList(new LambdaQueryWrapper<Strategy>()
                        .eq(Strategy::getUserId, principal.getId())
                        .orderByDesc(Strategy::getIsDefault)
                        .orderByDesc(Strategy::getUpdatedAt)
                        .orderByDesc(Strategy::getId))
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public StrategyResponse latestMine(JwtUserPrincipal principal) {
        ensureRealUser(principal);
        Strategy strategy = strategyMapper.selectOne(new LambdaQueryWrapper<Strategy>()
                .eq(Strategy::getUserId, principal.getId())
                .orderByDesc(Strategy::getIsDefault)
                .orderByDesc(Strategy::getUpdatedAt)
                .orderByDesc(Strategy::getId)
                .last("LIMIT 1"));

        if (strategy == null) {
            return null;
        }
        return toResponse(strategy);
    }

    public StrategyResponse getMineById(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        return toResponse(requireOwnedStrategy(principal.getId(), id));
    }

    @Transactional
    public StrategyResponse update(JwtUserPrincipal principal, Long id, StrategyUpdateRequest request) {
        ensureRealUser(principal);
        validateCode(request.getCode());

        Strategy strategy = requireOwnedStrategy(principal.getId(), id);
        boolean makeDefault = Boolean.TRUE.equals(request.getIsDefault());
        if (makeDefault) {
            clearDefaultStrategies(principal.getId());
        }

        strategy.setName(cleanName(request.getName()));
        strategy.setDescription(cleanNullable(request.getDescription()));
        strategy.setLanguage(cleanLanguage(request.getLanguage()));
        strategy.setCode(request.getCode());
        strategy.setIsDefault(makeDefault);

        strategyMapper.updateById(strategy);
        return toResponse(strategyMapper.selectById(id));
    }

    @Transactional
    public StrategyResponse setDefault(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        Strategy strategy = requireOwnedStrategy(principal.getId(), id);
        clearDefaultStrategies(principal.getId());
        strategy.setIsDefault(true);
        strategyMapper.updateById(strategy);
        return toResponse(strategyMapper.selectById(id));
    }

    @Transactional
    public StrategyResponse duplicate(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        Strategy source = requireOwnedStrategy(principal.getId(), id);

        Strategy copy = new Strategy();
        copy.setUserId(principal.getId());
        copy.setName(makeCopyName(source.getName()));
        copy.setDescription(source.getDescription());
        copy.setLanguage(source.getLanguage());
        copy.setCode(source.getCode());
        copy.setIsDefault(false);

        strategyMapper.insert(copy);
        return toResponse(strategyMapper.selectById(copy.getId()));
    }

    @Transactional
    public void delete(JwtUserPrincipal principal, Long id) {
        ensureRealUser(principal);
        Strategy strategy = requireOwnedStrategy(principal.getId(), id);
        strategyMapper.deleteById(strategy.getId());
    }

    private Strategy requireOwnedStrategy(Long userId, Long strategyId) {
        Strategy strategy = strategyMapper.selectOne(new LambdaQueryWrapper<Strategy>()
                .eq(Strategy::getId, strategyId)
                .eq(Strategy::getUserId, userId)
                .last("LIMIT 1"));
        if (strategy == null) {
            throw new BusinessException("Strategy not found.");
        }
        return strategy;
    }

    private void clearDefaultStrategies(Long userId) {
        strategyMapper.update(null, new LambdaUpdateWrapper<Strategy>()
                .eq(Strategy::getUserId, userId)
                .set(Strategy::getIsDefault, false));
    }

    private void ensureRealUser(JwtUserPrincipal principal) {
        if (principal == null || principal.getId() == null || principal.getId() <= 0 || "GUEST".equals(principal.getRole())) {
            throw new BusinessException("Guest users cannot save strategies. Please register or log in first.");
        }
    }

    private void validateCode(String code) {
        if (!StringUtils.hasText(code)) {
            throw new BusinessException("Strategy code cannot be empty.");
        }
        if (code.length() > MAX_CODE_LENGTH) {
            throw new BusinessException("Strategy code is too long. Maximum length is 60000 characters.");
        }
        if (!code.contains("function onTick")) {
            throw new BusinessException("Strategy code must define function onTick(game).");
        }
    }

    private String cleanName(String name) {
        String value = name == null ? "Untitled Strategy" : name.trim();
        return value.isBlank() ? "Untitled Strategy" : value;
    }

    private String cleanNullable(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        return value.trim();
    }

    private String cleanLanguage(String language) {
        if (!StringUtils.hasText(language)) {
            return "javascript";
        }
        return language.trim().toLowerCase();
    }

    private String makeCopyName(String originalName) {
        String base = StringUtils.hasText(originalName) ? originalName.trim() : "Untitled Strategy";
        String copyName = base + " Copy";
        if (copyName.length() <= MAX_NAME_LENGTH) {
            return copyName;
        }
        return base.substring(0, Math.max(0, MAX_NAME_LENGTH - 5)).trim() + " Copy";
    }

    private StrategyResponse toResponse(Strategy strategy) {
        if (strategy == null) {
            return null;
        }
        return new StrategyResponse(
                strategy.getId(),
                strategy.getUserId(),
                strategy.getName(),
                strategy.getDescription(),
                strategy.getLanguage(),
                strategy.getCode(),
                strategy.getIsDefault(),
                strategy.getCreatedAt(),
                strategy.getUpdatedAt()
        );
    }
}
