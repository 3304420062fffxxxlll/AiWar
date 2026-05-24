package com.codewar.arena.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
public class JwtProperties {
    private String secret;
    private Long accessTokenExpirationMinutes;
    private Long guestTokenExpirationMinutes;

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public Long getAccessTokenExpirationMinutes() {
        return accessTokenExpirationMinutes;
    }

    public void setAccessTokenExpirationMinutes(Long accessTokenExpirationMinutes) {
        this.accessTokenExpirationMinutes = accessTokenExpirationMinutes;
    }

    public Long getGuestTokenExpirationMinutes() {
        return guestTokenExpirationMinutes;
    }

    public void setGuestTokenExpirationMinutes(Long guestTokenExpirationMinutes) {
        this.guestTokenExpirationMinutes = guestTokenExpirationMinutes;
    }
}
