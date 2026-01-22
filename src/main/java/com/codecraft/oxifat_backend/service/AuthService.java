package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.UsuarioDto;
import com.codecraft.oxifat_backend.entity.UsuarioEntity;
import com.codecraft.oxifat_backend.exception.BadRequestException;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDto registrar(UsuarioDto req) {
        if (req.getEmail() == null || req.getEmail().isBlank()) {
            throw new BadRequestException("Email requerido");
        }
        if (req.getPassword() == null || req.getPassword().length() < 7 || req.getPassword().length() > 20) {
            throw new BadRequestException("Password inválida (7-20)");
        }
        if (usuarioRepository.existsByEmail(req.getEmail().trim().toLowerCase())) {
            throw new BadRequestException("Ya existe un usuario con ese email");
        }

        UsuarioEntity entity = UsuarioEntity.builder()
                .nombre(req.getNombre())
                .email(req.getEmail().trim().toLowerCase())
                .password(req.getPassword())
                .rol(req.getRol() == null ? "CLIENTE" : req.getRol())
                .alturaCm(req.getAlturaCm())
                .pesoKg(req.getPesoKg())
                .padecimientos(req.getPadecimientos())
                .build();

        UsuarioEntity guardado = usuarioRepository.save(entity);

        // De regreso, no enviamos password
        return toDtoSinPassword(guardado);
    }

    public UsuarioDto login(UsuarioDto req) {
        String email = req.getEmail() == null ? null : req.getEmail().trim().toLowerCase();
        String pass = req.getPassword();

        UsuarioEntity u = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Credenciales incorrectas"));

        if (pass == null || !pass.equals(u.getPassword())) {
            throw new NotFoundException("Credenciales incorrectas");
        }

        return toDtoSinPassword(u);
    }

    public UsuarioDto loginAdmin(UsuarioDto req) {
        UsuarioDto dto = login(req);
        if (dto.getRol() == null || !"ADMIN".equalsIgnoreCase(dto.getRol())) {
            throw new BadRequestException("No eres admin");
        }
        return dto;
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
}
