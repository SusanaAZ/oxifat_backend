package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contenido_secciones")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ContenidoSeccionEntity {

    @Id
    @Column(length = 80)
    private String clave; // ADVERTENCIAS, ALIMENTACION, DIETAS, FAQ, BENEFICIOS, CONOCE, PREGUNTAS_FRECUENTES

    private String titulo;

    @Column(length = 8000)
    private String contenido;
}
