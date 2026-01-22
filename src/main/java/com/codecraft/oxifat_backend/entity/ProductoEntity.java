package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productos")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nombre;

    @Column(length = 800)
    private String descripcion;

    @Column(nullable=false)
    private Double precio;

    private String tipo; // ej: "PAQUETE", "SUPLEMENTO", etc.

    @Column(nullable=false)
    private boolean activo;
}
