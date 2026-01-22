package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarItemCarritoRequestDto {
    private Long itemId;
    private Integer cantidad;
}