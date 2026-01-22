package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class PreguntaRequestDto {
    private Long usuarioId;
    private String texto;
}
