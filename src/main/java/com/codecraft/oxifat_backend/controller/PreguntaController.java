package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.*;
import com.codecraft.oxifat_backend.service.PreguntaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/preguntas")
@RequiredArgsConstructor
public class PreguntaController {

    private final PreguntaService preguntaService;

    // Usuario: crear pregunta
    @PostMapping("/{usuarioId}")
    public PreguntaDto crear(@PathVariable Long usuarioId,
                             @RequestBody CrearPreguntaRequestDto req) {
        return preguntaService.crear(usuarioId, req);
    }

    // Usuario: ver sus preguntas
    @GetMapping("/mis/{usuarioId}")
    public List<PreguntaDto> mis(@PathVariable Long usuarioId) {
        return preguntaService.misPreguntas(usuarioId);
    }

    // Admin: ver pendientes
    @GetMapping("/admin/pendientes")
    public List<PreguntaDto> pendientes() {
        return preguntaService.pendientes();
    }

    // Admin: responder
    @PutMapping("/{preguntaId}/responder")
    public PreguntaDto responder(@PathVariable Long preguntaId,
                                 @RequestBody ResponderPreguntaRequestDto req) {
        return preguntaService.responder(preguntaId, req);
    }
}
