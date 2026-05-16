package com.bibliotecadigital.mslibros.service;

import com.bibliotecadigital.mslibros.entity.EntityLibro;
import com.bibliotecadigital.mslibros.repositorylibro.RepositoryLibro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceLibro {

    private final RepositoryLibro repository;

    public List<EntityLibro> listarLibros() {
        return repository.findAll();
    }

    public EntityLibro guardarLibro(EntityLibro libro) {
        return repository.save(libro);
    }

    public void eliminarLibro(Long id) {
        repository.deleteById(id);
    }
}