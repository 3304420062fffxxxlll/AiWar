package com.codewar.arena.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.codewar.arena.dto.AuthResponse;
import com.codewar.arena.dto.LoginRequest;
import com.codewar.arena.dto.RegisterRequest;
import com.codewar.arena.dto.UserProfileResponse;
import com.codewar.arena.entity.User;
import com.codewar.arena.enums.UserRole;
import com.codewar.arena.enums.UserStatus;
import com.codewar.arena.exception.BusinessException;
import com.codewar.arena.mapper.UserMapper;
import com.codewar.arena.security.JwtTokenProvider;
import com.codewar.arena.security.JwtUserPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.UUID;

@Service
public class AuthService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(UserMapper userMapper,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        String email = request.getEmail().trim().toLowerCase();

        if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
            throw new BusinessException("Username can only contain letters, numbers, and underscores.");
        }

        if (existsByUsername(username)) {
            throw new BusinessException("Username already exists.");
        }

        if (existsByEmail(email)) {
            throw new BusinessException("Email already exists.");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserRole.USER);
        user.setStatus(UserStatus.ACTIVE);

        userMapper.insert(user);

        return buildUserAuthResponse(user, jwtTokenProvider.getAccessTokenExpirationMinutes());
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getEmail, email)
                .last("LIMIT 1"));

        if (user == null) {
            throw new BusinessException("Invalid email or password.");
        }

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new BusinessException("This account has been disabled.");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException("Invalid email or password.");
        }

        long expiresInMinutes = Boolean.TRUE.equals(request.getRemember())
                ? jwtTokenProvider.getAccessTokenExpirationMinutes()
                : 60;

        return buildUserAuthResponse(user, expiresInMinutes);
    }

    public AuthResponse guestLogin() {
        String guestSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        UserProfileResponse profile = new UserProfileResponse(
                0L,
                "Guest_" + guestSuffix,
                null,
                UserRole.GUEST.name()
        );

        String token = jwtTokenProvider.createToken(
                profile.getId(),
                profile.getUsername(),
                profile.getEmail(),
                profile.getRole(),
                jwtTokenProvider.getGuestTokenExpirationMinutes()
        );

        return new AuthResponse(token, jwtTokenProvider.getGuestTokenExpiresInSeconds(), profile);
    }

    public UserProfileResponse me(JwtUserPrincipal principal) {
        if (principal == null || !StringUtils.hasText(principal.getUsername())) {
            throw new BusinessException("Invalid token.");
        }
        return new UserProfileResponse(
                principal.getId(),
                principal.getUsername(),
                principal.getEmail(),
                principal.getRole()
        );
    }

    private boolean existsByUsername(String username) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        return count != null && count > 0;
    }

    private boolean existsByEmail(String email) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getEmail, email));
        return count != null && count > 0;
    }

    private AuthResponse buildUserAuthResponse(User user, long expiresInMinutes) {
        UserProfileResponse profile = toProfile(user);
        String token = jwtTokenProvider.createToken(
                profile.getId(),
                profile.getUsername(),
                profile.getEmail(),
                profile.getRole(),
                expiresInMinutes
        );
        return new AuthResponse(token, expiresInMinutes * 60, profile);
    }

    private UserProfileResponse toProfile(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}
