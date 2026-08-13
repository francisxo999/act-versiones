package com.example.holaMundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HolaMundoV1Controller {
    @GetMapping
    public String holaMundo() {
        return "Hola Mundo v1.0.0";
    }

    @PostMapping
    public String despedida() {
        return "Despedida v1.1.0";
    }

}
