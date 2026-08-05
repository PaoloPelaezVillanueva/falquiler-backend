package com.flor.alquiler.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    private final String adminUsername;
    private final String adminPasswordHash;
    private final Duration tokenDuration;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final Map<String, Instant> tokens = new ConcurrentHashMap<>();

    public AuthService(
            @Value("${app.admin.username}") String adminUsername,
            @Value("${app.admin.password-hash}") String adminPasswordHash,
            @Value("${app.auth.token-hours:8}") long tokenHours
    ) {
        this.adminUsername = adminUsername;
        this.adminPasswordHash = adminPasswordHash;
        this.tokenDuration = Duration.ofHours(Math.max(1, tokenHours));
    }

    public Optional<String> iniciarSesion(String username, String password) {
        limpiarExpirados();
        if (username == null || password == null
                || !adminUsername.equalsIgnoreCase(username.trim())
                || !passwordEncoder.matches(password, adminPasswordHash)) {
            return Optional.empty();
        }

        String token = UUID.randomUUID() + "." + UUID.randomUUID();
        tokens.put(token, Instant.now().plus(tokenDuration));
        return Optional.of(token);
    }

    public boolean esValido(String token) {
        Instant expiration = tokens.get(token);
        if (expiration == null || expiration.isBefore(Instant.now())) {
            tokens.remove(token);
            return false;
        }
        return true;
    }

    public void cerrarSesion(String token) {
        if (token != null) {
            tokens.remove(token);
        }
    }

    public String nombreAdministradora() {
        return adminUsername;
    }

    private void limpiarExpirados() {
        Instant now = Instant.now();
        tokens.entrySet().removeIf(entry -> entry.getValue().isBefore(now));
    }
}
