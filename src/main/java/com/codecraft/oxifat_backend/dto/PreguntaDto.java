package com.codecraft.oxifat_backend.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PreguntaDto {
    private Long id;
    private Long usuarioId;
    private String texto;
    private String respuesta;
    private String estado;
    private LocalDateTime creadaEn;
}
