package com.codecraft.oxifat_backend.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class UsuarioDto {
    private Long id;
    private String nombre;
    private String email;
    private String password; // para login/registro (en respuesta lo regresamos null)
    private String rol;
    private Double alturaCm;
    private Double pesoKg;
    private String padecimientos;
}
