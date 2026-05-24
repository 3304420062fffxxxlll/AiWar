package com.codewar.arena.security;

import java.security.Principal;

public class JwtUserPrincipal implements Principal {
    private final Long id;
    private final String username;
    private final String email;
    private final String role;

    public JwtUserPrincipal(Long id, String username, String email, String role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String getName() {
        return username;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
