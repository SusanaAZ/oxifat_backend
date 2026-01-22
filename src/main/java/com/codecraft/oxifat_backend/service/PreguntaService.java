package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.CrearPreguntaRequestDto;
import com.codecraft.oxifat_backend.dto.PreguntaDto;
import com.codecraft.oxifat_backend.dto.ResponderPreguntaRequestDto;
import com.codecraft.oxifat_backend.entity.PreguntaClienteEntity;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.PreguntaClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PreguntaService {

    private final PreguntaClienteRepository repo;

    @Transactional
    public PreguntaDto crear(Long usuarioId, CrearPreguntaRequestDto req) {
        if (usuarioId == null) throw new BadRequestException("usuarioId requerido");
        if (req == null || req.getTexto() == null || req.getTexto().trim().isEmpty()) {
            throw new BadRequestException("texto requerido");
        }

        PreguntaClienteEntity e = PreguntaClienteEntity.builder()
                .usuarioId(usuarioId)
                .texto(req.getTexto().trim())
                .respuesta(null)
                .estado("PENDIENTE")
                .creadaEn(LocalDateTime.now())
                .build();

        return toDto(repo.save(e));
    }

    @Transactional(readOnly = true)
    public List<PreguntaDto> misPreguntas(Long usuarioId) {
        if (usuarioId == null) throw new BadRequestException("usuarioId requerido");
        return repo.findByUsuarioIdOrderByCreadaEnDesc(usuarioId).stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PreguntaDto> pendientes() {
        return repo.findByEstadoOrderByCreadaEnAsc("PENDIENTE").stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public PreguntaDto responder(Long preguntaId, ResponderPreguntaRequestDto req) {
        if (preguntaId == null) throw new BadRequestException("preguntaId requerido");
        if (req == null || req.getRespuesta() == null || req.getRespuesta().trim().isEmpty()) {
            throw new BadRequestException("respuesta requerida");
        }

        PreguntaClienteEntity e = repo.findById(preguntaId)
                .orElseThrow(() -> new NotFoundException("Pregunta no encontrada"));

        e.setRespuesta(req.getRespuesta().trim());
        e.setEstado("RESPONDIDA");

        return toDto(repo.save(e));
    }

    private PreguntaDto toDto(PreguntaClienteEntity e) {
        return PreguntaDto.builder()
                .id(e.getId())
                .usuarioId(e.getUsuarioId())
                .texto(e.getTexto())
                .respuesta(e.getRespuesta())
                .estado(e.getEstado())
                .creadaEn(e.getCreadaEn())
                .build();
    }
}
