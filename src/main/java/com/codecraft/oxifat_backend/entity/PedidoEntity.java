package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="usuario_id", nullable=false)
    private UsuarioEntity usuario;

    @Column(nullable=false, length = 900)
    private String direccion;

    @Column(nullable=false)
    private String paqueteria; // FEDEX, DHL, ESTAFETA

    @Column(nullable=false)
    private String estado; // CREADO, ENVIADO, ENTREGADO, CANCELADO

    @Column(nullable=false, precision = 12, scale = 2)
    private BigDecimal total;

    private LocalDateTime creadoEn;
}
