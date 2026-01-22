package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.*;
import com.codecraft.oxifat_backend.entity.*;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.CarritoRepository;
import com.codecraft.oxifat_backend.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public CarritoDto obtenerCarrito(Long usuarioId) {
        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseGet(() -> carritoRepository.save(
                        CarritoEntity.builder().usuarioId(usuarioId).build()
                ));
        return toDto(carrito);
    }

    @Transactional
    public CarritoDto agregarProducto(Long usuarioId, AgregarCarritoRequestDto req) {
        if (req == null) throw new BadRequestException("Request requerido");
        if (req.getProductoId() == null) throw new BadRequestException("productoId requerido");
        if (req.getCantidad() <= 0) throw new BadRequestException("cantidad debe ser > 0");

        ProductoEntity producto = productoRepository.findById(req.getProductoId())
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseGet(() -> carritoRepository.save(CarritoEntity.builder().usuarioId(usuarioId).build()));

        // Si ya existe el producto, solo incrementa
        CarritoItemEntity existente = carrito.getItems().stream()
                .filter(it -> it.getProducto() != null && it.getProducto().getId().equals(producto.getId()))
                .findFirst()
                .orElse(null);

        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + req.getCantidad());
        } else {
            CarritoItemEntity nuevo = CarritoItemEntity.builder()
                    .carrito(carrito)
                    .producto(producto)
                    .cantidad(req.getCantidad())
                    .precioUnitario(producto.getPrecio())
                    .build();
            carrito.getItems().add(nuevo);
        }

        CarritoEntity guardado = carritoRepository.save(carrito);
        return toDto(guardado);
    }

    @Transactional
    public CarritoDto actualizarItem(Long usuarioId, ActualizarItemCarritoRequestDto req) {
        if (req == null) throw new BadRequestException("Request requerido");
        if (req.getItemId() == null) throw new BadRequestException("itemId requerido");

        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new NotFoundException("Carrito no encontrado"));

        CarritoItemEntity item = carrito.getItems().stream()
                .filter(it -> it.getId() != null && it.getId().equals(req.getItemId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Item no encontrado en el carrito"));

        // Si cantidad <= 0, lo eliminamos
        if (req.getCantidad() <= 0) {
            carrito.getItems().remove(item); // orphanRemoval=true lo borra
        } else {
            item.setCantidad(req.getCantidad());
        }

        CarritoEntity guardado = carritoRepository.save(carrito);
        return toDto(guardado);
    }

    @Transactional
    public CarritoDto eliminarItem(Long usuarioId, Long itemId) {
        if (itemId == null) throw new BadRequestException("itemId requerido");

        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new NotFoundException("Carrito no encontrado"));

        CarritoItemEntity item = carrito.getItems().stream()
                .filter(it -> it.getId() != null && it.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Item no encontrado en el carrito"));

        carrito.getItems().remove(item);

        CarritoEntity guardado = carritoRepository.save(carrito);
        return toDto(guardado);
    }

    @Transactional
    public void vaciarCarrito(Long usuarioId) {
        CarritoEntity carrito = carritoRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new NotFoundException("Carrito no encontrado"));
        carrito.getItems().clear();
        carritoRepository.save(carrito);
    }

    // ===================== MAPPERS =====================

    private CarritoDto toDto(CarritoEntity c) {
        List<CarritoItemDto> items = c.getItems().stream()
                .map(this::toItemDto)
                .toList();

        double total = items.stream()
                .mapToDouble(i -> i.getSubtotal() == null ? 0 : i.getSubtotal())
                .sum();

        return CarritoDto.builder()
                .id(c.getId())
                .usuarioId(c.getUsuarioId())
                .items(items)
                .total(total)
                .build();
    }

    private CarritoItemDto toItemDto(CarritoItemEntity it) {
        ProductoEntity p = it.getProducto();

        ProductoDto productoDto = ProductoDto.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .descripcion(p.getDescripcion())
                .precio(p.getPrecio())
                .tipo(p.getTipo())
                .activo(p.isActivo())
                .build();

        double subtotal = (it.getPrecioUnitario() == null ? 0 : it.getPrecioUnitario())
                * (it.getCantidad() == null ? 0 : it.getCantidad());

        return CarritoItemDto.builder()
                .id(it.getId())
                .producto(productoDto)
                .cantidad(it.getCantidad())
                .subtotal(subtotal)
                .build();
    }
}
