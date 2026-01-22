package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.PreguntaDto;
import com.codecraft.oxifat_backend.entity.PreguntaClienteEntity;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.repository.PreguntaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PreguntasService {

    private final PreguntaRepository preguntaRepository;

    public PreguntaDto crear(Long usuarioId, PreguntaDto req) {
        if (req.getTexto() == null || req.getTexto().isBlank()) {
            throw new BadRequestException("Texto requerido");
        }

        PreguntaClienteEntity entity = PreguntaClienteEntity.builder()
                .usuarioId(usuarioId)
                .texto(req.getTexto())
                .respuesta(null)
                .estado("PENDIENTE")
                .creadaEn(LocalDateTime.now())
                .build();

        PreguntaClienteEntity guardada = preguntaRepository.save(entity);
        return toDto(guardada);
    }

    public List<PreguntaDto> obtenerMisPreguntas(Long usuarioId) {
        return preguntaRepository.findByUsuarioIdOrderByCreadaEnDesc(usuarioId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private PreguntaDto toDto(PreguntaClienteEntity p) {
        return PreguntaDto.builder()
                .id(p.getId())
                .usuarioId(p.getUsuarioId())
                .texto(p.getTexto())
                .respuesta(p.getRespuesta())
                .estado(p.getEstado())
                .creadaEn(p.getCreadaEn())
                .build();
    }
}
