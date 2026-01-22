package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.ConfirmarPedidoRequestDto;
import com.codecraft.oxifat_backend.dto.PedidoDto;
import com.codecraft.oxifat_backend.dto.PedidoItemDto;
import com.codecraft.oxifat_backend.entity.*;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.CarritoRepository;
import com.codecraft.oxifat_backend.repository.PedidoItemRepository;
import com.codecraft.oxifat_backend.repository.PedidoRepository;
import com.codecraft.oxifat_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final UsuarioRepository usuarioRepository;
    private final CarritoRepository carritoRepository;
    private final PedidoRepository pedidoRepository;
    private final PedidoItemRepository pedidoItemRepository;

    @Transactional
    public PedidoDto confirmarDesdeCarrito(Long usuarioId, ConfirmarPedidoRequestDto req) {
        if (req == null) throw new BadRequestException("Request requerido");
        if (req.getDireccion() == null || req.getDireccion().isBlank())
            throw new BadRequestException("Dirección requerida");
        if (req.getPaqueteria() == null || req.getPaqueteria().isBlank())
            throw new BadRequestException("Paquetería requerida");

        UsuarioEntity usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new NotFoundException("Carrito no encontrado"));

        if (carrito.getItems() == null || carrito.getItems().isEmpty()) {
            throw new BadRequestException("Tu carrito está vacío");
        }

        BigDecimal total = BigDecimal.ZERO;
        for (CarritoItemEntity it : carrito.getItems()) {
            BigDecimal precio = BigDecimal.valueOf(it.getPrecioUnitario() == null ? 0 : it.getPrecioUnitario());
            BigDecimal cantidad = BigDecimal.valueOf(it.getCantidad() == null ? 0 : it.getCantidad());
            total = total.add(precio.multiply(cantidad));
        }

        PedidoEntity pedido = PedidoEntity.builder()
                .usuario(usuario)
                .direccion(req.getDireccion())
                .paqueteria(req.getPaqueteria())
                .estado("CREADO")
                .total(total)
                .creadoEn(LocalDateTime.now())
                .build();

        PedidoEntity guardado = pedidoRepository.save(pedido);

        List<PedidoItemEntity> items = carrito.getItems().stream().map(ci -> PedidoItemEntity.builder()
                .pedido(guardado)
                .producto(ci.getProducto())
                .cantidad(ci.getCantidad() == null ? 0 : ci.getCantidad())
                .precioUnitario(BigDecimal.valueOf(ci.getPrecioUnitario() == null ? 0 : ci.getPrecioUnitario()))
                .build()
        ).toList();

        pedidoItemRepository.saveAll(items);

        // Vaciar carrito después de confirmar
        carrito.getItems().clear();
        carritoRepository.save(carrito);

        return toDto(guardado, items);
    }

    private PedidoDto toDto(PedidoEntity pedido, List<PedidoItemEntity> items) {
        List<PedidoItemDto> dtoItems = items.stream().map(it -> {
            double precio = it.getPrecioUnitario() == null ? 0 : it.getPrecioUnitario().doubleValue();
            double subtotal = precio * it.getCantidad();
            return PedidoItemDto.builder()
                    .productoId(it.getProducto().getId())
                    .nombre(it.getProducto().getNombre())
                    .cantidad(it.getCantidad())
                    .precioUnitario(precio)
                    .subtotal(subtotal)
                    .build();
        }).toList();

        return PedidoDto.builder()
                .id(pedido.getId())
                .usuarioId(pedido.getUsuario().getId())
                .direccion(pedido.getDireccion())
                .paqueteria(pedido.getPaqueteria())
                .estado(pedido.getEstado())
                .total(pedido.getTotal() == null ? 0 : pedido.getTotal().doubleValue())
                .creadoEn(pedido.getCreadoEn() == null ? null : pedido.getCreadoEn().toString())
                .items(dtoItems)
                .build();
    }
}
