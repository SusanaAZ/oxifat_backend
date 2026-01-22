package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.ContenidoSeccionDto;
import com.codecraft.oxifat_backend.dto.ContenidoUpdateRequestDto;
import com.codecraft.oxifat_backend.service.ContenidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contenido")
@RequiredArgsConstructor
public class ContenidoController {

    private final ContenidoService contenidoService;

    @GetMapping("/{clave}")
    public ContenidoSeccionDto obtener(@PathVariable String clave) {
        return contenidoService.obtener(clave);
    }

    @PutMapping("/{clave}")
    public ContenidoSeccionDto actualizar(@PathVariable String clave,
                                          @RequestBody ContenidoUpdateRequestDto req) {
        return contenidoService.actualizar(clave, req);
    }
}
