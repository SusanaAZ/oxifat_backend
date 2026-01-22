package com.codecraft.oxifat_backend.repository;

import com.codecraft.oxifat_backend.entity.PreguntaClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<PreguntaClienteEntity, Long> {
    List<PreguntaClienteEntity> findByUsuarioIdOrderByCreadaEnDesc(Long usuarioId);
}
