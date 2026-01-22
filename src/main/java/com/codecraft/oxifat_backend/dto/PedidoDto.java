package com.codecraft.oxifat_backend.dto;

import lombok.*;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PedidoDto {
    private Long id;
    private Long usuarioId;
    private String direccion;
    private String paqueteria;
    private String estado;
    private double total;
    private String creadoEn;
    private List<PedidoItemDto> items;
}
