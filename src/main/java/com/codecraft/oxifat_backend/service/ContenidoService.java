package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.ContenidoSeccionDto;
import com.codecraft.oxifat_backend.dto.ContenidoUpdateRequestDto;
import com.codecraft.oxifat_backend.entity.ContenidoSeccionEntity;
import com.codecraft.oxifat_backend.repository.ContenidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContenidoService {

    private final ContenidoRepository contenidoRepository;

    @Transactional(readOnly = true)
    public ContenidoSeccionDto obtener(String clave) {
        return contenidoRepository.findById(clave)
                .map(this::toDto)
                .orElseGet(() -> ContenidoSeccionDto.builder()
                        .clave(clave)
                        .titulo(clave)
                        .contenido("")
                        .build());
    }

    @Transactional
    public ContenidoSeccionDto actualizar(String clave, ContenidoUpdateRequestDto req) {
        ContenidoSeccionEntity e = contenidoRepository.findById(clave)
                .orElse(ContenidoSeccionEntity.builder().clave(clave).titulo(clave).contenido("").build());

        e.setContenido(req.getContenido() != null ? req.getContenido() : "");
        return toDto(contenidoRepository.save(e));
    }

    private ContenidoSeccionDto toDto(ContenidoSeccionEntity e) {
        return ContenidoSeccionDto.builder()
                .clave(e.getClave())
                .titulo(e.getTitulo())
                .contenido(e.getContenido())
                .build();
    }
}
