package com.codecraft.oxifat_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConfirmarPedidoRequestDto {
    private String direccion;
    private String paqueteria; // FEDEX, DHL, ESTAFETA
}
