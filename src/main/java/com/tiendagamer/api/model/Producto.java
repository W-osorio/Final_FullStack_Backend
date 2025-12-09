package com.tiendagamer.api.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String marca;
    private String estado;
    private Integer precio;

    @Column(length = 1000)
    private String descripcion;

    // ruta de la imagen (igual que en tu front)
    private String poster;
}
