package com.bibliotecadigital.mslibros.repositorylibro;

import com.bibliotecadigital.mslibros.entity.EntityLibro;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryLibro extends JpaRepository<EntityLibro, Long> {
}