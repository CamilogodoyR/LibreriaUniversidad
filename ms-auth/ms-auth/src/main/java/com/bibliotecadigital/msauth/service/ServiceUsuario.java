package com.bibliotecadigital.msauth.service;

import com.bibliotecadigital.msauth.entity.EntityUsuario;
import com.bibliotecadigital.msauth.repository.RepositoryUsuario;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceUsuario {

    private final RepositoryUsuario repository;

    public List<EntityUsuario> listarUsuarios() {
        return repository.findAll();
    }

    public EntityUsuario guardarUsuario(EntityUsuario usuario) {
        return repository.save(usuario);
    }
}
