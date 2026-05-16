package com.bibliotecadigital.msauth.entity;

import jakarta.persistence.*;

import lombok.*;

@Entity

@Table(name = "usuarios")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntityUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreUsuario;

    private String contrasenia;

    private String rol;
}