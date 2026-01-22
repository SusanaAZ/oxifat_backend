package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CarritoItemDto {
    private Long id;
    private ProductoDto producto;
    private Integer cantidad;
    private Double subtotal;
}
