package com.codecraft.oxifat_backend.repository;

import com.codecraft.oxifat_backend.entity.PedidoEntity;
import com.codecraft.oxifat_backend.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {
    List<PedidoEntity> findByUsuarioOrderByCreadoEnDesc(UsuarioEntity usuario);
}
