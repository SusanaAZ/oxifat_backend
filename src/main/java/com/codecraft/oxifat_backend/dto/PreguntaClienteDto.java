package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PreguntaClienteDto {
    private Long id;
    private Long usuarioId;
    private String pregunta;
    private String respuesta;
    private String estado;
    private String fechaPregunta;
    private String fechaRespuesta;
}
