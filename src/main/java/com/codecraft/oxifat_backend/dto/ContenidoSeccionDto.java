package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ContenidoSeccionDto {
    private String clave;
    private String titulo;
    private String contenido;
}
