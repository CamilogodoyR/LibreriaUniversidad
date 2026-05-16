package com.bibliotecadigital.msauth.configauth;

import com.bibliotecadigital.msauth.entity.EntityUsuario;
import com.bibliotecadigital.msauth.repository.RepositoryUsuario;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class ConfigAdmin {

    private final RepositoryUsuario repository;

    @Bean
    CommandLineRunner crearAdmin() {

        return args -> {

            if(repository.findByNombreUsuario("admin").isEmpty()) {

                EntityUsuario admin = EntityUsuario.builder()
                        .nombreUsuario("admin")
                        .contrasenia("Sysadmin.2026")
                        .rol("ADMIN")
                        .build();

                repository.save(admin);

                System.out.println("Administrador creado");
            }
        } ;
    }
}