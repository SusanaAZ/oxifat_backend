package com.codecraft.oxifat_backend.dto;

import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CarritoDto {
    private Long id;
    private Long usuarioId;
    private List<CarritoItemDto> items;
    private Double total;
}
