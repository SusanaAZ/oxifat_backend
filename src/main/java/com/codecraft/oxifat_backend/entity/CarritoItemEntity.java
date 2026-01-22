package com.codecraft.oxifat_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carrito_items")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CarritoItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "carrito_id")
    private CarritoEntity carrito;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "producto_id")
    private ProductoEntity producto;

    @Column(nullable=false)
    private Integer cantidad;

    @Column(nullable=false)
    private Double precioUnitario;
}
