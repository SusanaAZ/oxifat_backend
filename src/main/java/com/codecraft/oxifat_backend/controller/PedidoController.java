package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.ConfirmarPedidoRequestDto;
import com.codecraft.oxifat_backend.dto.PedidoDto;
import com.codecraft.oxifat_backend.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    // ✅ Endpoint correcto (body JSON)
    // POST /api/pedidos/{usuarioId}/confirmar
    @PostMapping("/{usuarioId}/confirmar")
    public PedidoDto confirmar(@PathVariable Long usuarioId,
                               @RequestBody ConfirmarPedidoRequestDto req) {
        return pedidoService.confirmarDesdeCarrito(usuarioId, req);
    }
}
