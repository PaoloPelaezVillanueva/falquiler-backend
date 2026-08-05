package com.flor.alquiler.controller;

import com.flor.alquiler.config.BearerTokenFilter;
import com.flor.alquiler.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("estado", "disponible");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {
        return authService.iniciarSesion(request.username(), request.password())
                .<ResponseEntity<Map<String, String>>>map(token -> ResponseEntity.ok(Map.of(
                        "token", token,
                        "nombre", authService.nombreAdministradora()
                )))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("mensaje", "Usuario o contraseña incorrectos.")));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        authService.cerrarSesion(BearerTokenFilter.extraerToken(authorization));
        return ResponseEntity.noContent().build();
    }

    public record LoginRequest(String username, String password) {}
}
