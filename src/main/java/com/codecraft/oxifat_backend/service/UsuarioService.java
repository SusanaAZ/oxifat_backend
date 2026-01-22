package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.UsuarioDto;
import com.codecraft.oxifat_backend.entity.UsuarioEntity;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;


    public UsuarioDto obtener(Long id) {
        UsuarioEntity u = usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        return toDtoSinPassword(u);
    }

    public UsuarioDto actualizar(Long id, UsuarioDto req) {
        UsuarioEntity u = usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        // Actualiza SOLO lo editable (no rol, no email, no password aquí)
        if (req.getNombre() != null && !req.getNombre().isBlank()) {
            u.setNombre(req.getNombre());
        }

        if (req.getAlturaCm() != null) {
            if (req.getAlturaCm() < 0) throw new BadRequestException("Altura inválida");
            u.setAlturaCm(req.getAlturaCm());
        }

        if (req.getPesoKg() != null) {
            if (req.getPesoKg() < 0) throw new BadRequestException("Peso inválido");
            u.setPesoKg(req.getPesoKg());
        }

        if (req.getPadecimientos() != null) {
            u.setPadecimientos(req.getPadecimientos());
        }

        // ✅ OJO: save SIEMPRE entity
        UsuarioEntity guardado = usuarioRepository.save(u);

        return toDtoSinPassword(guardado);
    }

    private UsuarioDto toDtoSinPassword(UsuarioEntity u) {
        return UsuarioDto.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .email(u.getEmail())
                .password(null)
                .rol(u.getRol())
                .alturaCm(u.getAlturaCm())
                .pesoKg(u.getPesoKg())
                .padecimientos(u.getPadecimientos())
                .build();
    }
    public List<UsuarioDto> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toDtoSinPassword)
                .toList();
    }

}
