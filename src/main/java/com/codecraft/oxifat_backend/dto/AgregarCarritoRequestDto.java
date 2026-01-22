package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgregarCarritoRequestDto {
    private Long productoId;
    private Integer cantidad;
}

