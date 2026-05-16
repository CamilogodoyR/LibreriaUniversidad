package com.bibliotecadigital.msauth.controller;

import com.bibliotecadigital.msauth.entity.EntityUsuario;
import com.bibliotecadigital.msauth.service.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/auth")

@RequiredArgsConstructor
public class Controller {

    private final ServiceUsuario service;

    @GetMapping("/usuarios")
    public List<EntityUsuario> listarUsuarios() {

        return service.listarUsuarios();
    }

    @PostMapping("/usuarios")
    public EntityUsuario guardarUsuario(@RequestBody EntityUsuario usuario) {

        return service.guardarUsuario(usuario);
    }

    @GetMapping("/login")
    public String login() {

        return "Login exitoso admin";
    }
}