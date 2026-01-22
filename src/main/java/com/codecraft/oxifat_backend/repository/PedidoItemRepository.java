package com.codecraft.oxifat_backend.repository;

import com.codecraft.oxifat_backend.entity.PedidoItemEntity;
import com.codecraft.oxifat_backend.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoItemRepository extends JpaRepository<PedidoItemEntity, Long> {
    List<PedidoItemEntity> findByPedido(PedidoEntity pedido);
}
