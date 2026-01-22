package com.codecraft.oxifat_backend.repository;

import com.codecraft.oxifat_backend.entity.CarritoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarritoRepository extends JpaRepository<CarritoEntity, Long> {

    Optional<CarritoEntity> findByUsuarioId(Long usuarioId);

}
