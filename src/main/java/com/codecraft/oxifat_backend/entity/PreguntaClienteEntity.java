package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "preguntas_cliente")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PreguntaClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long usuarioId;

    @Column(nullable=false, length = 1000)
    private String texto;

    @Column(length = 1500)
    private String respuesta;

    @Column(nullable=false)
    private String estado; // PENDIENTE / RESPONDIDA

    @Column(nullable=false)
    private LocalDateTime creadaEn;
}
