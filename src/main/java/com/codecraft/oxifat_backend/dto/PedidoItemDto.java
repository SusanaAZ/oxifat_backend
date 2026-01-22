package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PedidoItemDto {
    private Long productoId;
    private String nombre;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
}
