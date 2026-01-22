package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.*;
import com.codecraft.oxifat_backend.service.CarritoService;
import com.codecraft.oxifat_backend.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;
    private final PedidoService pedidoService;

    @GetMapping("/{usuarioId}")
    public CarritoDto obtener(@PathVariable Long usuarioId) {
        return carritoService.obtenerCarrito(usuarioId);
    }

    @PostMapping("/{usuarioId}/agregar")
    public CarritoDto agregar(@PathVariable Long usuarioId,
                              @RequestBody AgregarCarritoRequestDto req) {
        return carritoService.agregarProducto(usuarioId, req);
    }

    @PutMapping("/{usuarioId}/actualizar")
    public CarritoDto actualizar(@PathVariable Long usuarioId,
                                 @RequestBody ActualizarItemCarritoRequestDto req) {
        return carritoService.actualizarItem(usuarioId, req);
    }

    @DeleteMapping("/{usuarioId}/item/{itemId}")
    public CarritoDto eliminarItem(@PathVariable Long usuarioId,
                                   @PathVariable Long itemId) {
        return carritoService.eliminarItem(usuarioId, itemId);
    }

    @PostMapping("/{usuarioId}/vaciar")
    public void vaciar(@PathVariable Long usuarioId) {
        carritoService.vaciarCarrito(usuarioId);
    }

    @PostMapping("/{usuarioId}/confirmar")
    public PedidoDto confirmar(@PathVariable Long usuarioId,
                               @RequestBody ConfirmarPedidoRequestDto req) {
        return pedidoService.confirmarDesdeCarrito(usuarioId, req);
    }
}
