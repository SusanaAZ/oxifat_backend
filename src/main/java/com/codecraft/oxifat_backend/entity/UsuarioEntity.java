package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String email;

    // Sin Spring Security: guardado plano (para proyecto escolar). Idealmente hashed.
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String rol; // CLIENTE / ADMIN

    private Double alturaCm;
    private Double pesoKg;

    @Column(length = 500)
    private String padecimientos;
}
