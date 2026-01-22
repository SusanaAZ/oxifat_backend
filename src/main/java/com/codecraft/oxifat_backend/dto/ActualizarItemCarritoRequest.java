package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ActualizarItemCarritoRequest {
    private Long itemId;
    private Integer cantidad;
}
