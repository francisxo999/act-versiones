package com.example.holaMundo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HolaMundoV1Controller {

    @GetMapping
    public String holaMundo(@AuthenticationPrincipal Jwt jwt) {
        String usuario = jwt.getSubject();
        return "Hola Mundo v1.0.0 " + usuario;
    }

    @PostMapping
    public String despedida(@AuthenticationPrincipal Jwt jwt) {
        String usuario = jwt.getSubject();
        return "Despedida v1.1.0 " + usuario;
    }

    @GetMapping("/public")
    public String endpointLibre() {
        return "endpoint sin validacion";
    }
}