package com.bibliotecadigital.mslibros.controller;

import com.bibliotecadigital.mslibros.entity.EntityLibro;
import com.bibliotecadigital.mslibros.service.ServiceLibro;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
public class Controller {

    private final ServiceLibro service;

    @GetMapping
    public List<EntityLibro> listarLibros() {
        return service.listarLibros();
    }

    @PostMapping
    public EntityLibro guardarLibro(@RequestBody EntityLibro libro) {
        return service.guardarLibro(libro);
    }

    @DeleteMapping("/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        service.eliminarLibro(id);
        return "Libro eliminado";
    }
}