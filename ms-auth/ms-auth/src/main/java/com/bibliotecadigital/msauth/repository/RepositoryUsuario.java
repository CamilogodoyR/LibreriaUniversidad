package com.bibliotecadigital.msauth.repository;

import com.bibliotecadigital.msauth.entity.EntityUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RepositoryUsuario extends JpaRepository<EntityUsuario, Long> {

    Optional<EntityUsuario> findByNombreUsuario(String nombreUsuario);
}
