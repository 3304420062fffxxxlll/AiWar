package com.codewar.arena.security;

import com.codewar.arena.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Component
public class JwtTokenProvider {
    private final JwtProperties jwtProperties;
    private final SecretKey signingKey;

    public JwtTokenProvider(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.signingKey = Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    public String createToken(Long userId, String username, String email, String role, long expiresInMinutes) {
        Instant now = Instant.now();
        Instant expiry = now.plusSeconds(expiresInMinutes * 60);

        var builder = Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("username", username)
                .claim("role", role)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry));

        if (email != null) {
            builder.claim("email", email);
        }

        return builder.signWith(signingKey).compact();
    }

    public Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public JwtUserPrincipal parsePrincipal(String token) {
        Claims claims = parseClaims(token);
        Long userId = Long.valueOf(claims.getSubject());
        String username = claims.get("username", String.class);
        String email = claims.get("email", String.class);
        String role = claims.get("role", String.class);
        return new JwtUserPrincipal(userId, username, email, role);
    }

    public long getAccessTokenExpiresInSeconds() {
        return jwtProperties.getAccessTokenExpirationMinutes() * 60;
    }

    public long getGuestTokenExpiresInSeconds() {
        return jwtProperties.getGuestTokenExpirationMinutes() * 60;
    }

    public long getAccessTokenExpirationMinutes() {
        return jwtProperties.getAccessTokenExpirationMinutes();
    }

    public long getGuestTokenExpirationMinutes() {
        return jwtProperties.getGuestTokenExpirationMinutes();
    }
}
