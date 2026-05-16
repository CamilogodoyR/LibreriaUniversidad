package com.bibliotecadigital.mslibros.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "libros")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntityLibro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String autor;

    private String categoria;

    private Integer stock;
}