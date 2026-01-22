package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AgregarCarritoRequest {
    private Long productoId;
    private Integer cantidad;
}
