package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "pedido_items")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PedidoItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="pedido_id", nullable=false)
    private PedidoEntity pedido;

    @ManyToOne(optional=false)
    @JoinColumn(name="producto_id", nullable=false)
    private ProductoEntity producto;

    @Column(nullable=false)
    private int cantidad;

    @Column(nullable=false, precision = 12, scale = 2)
    private BigDecimal precioUnitario;
}
