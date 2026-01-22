package com.codecraft.oxifat_backend.repository;

import com.codecraft.oxifat_backend.entity.ContenidoSeccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContenidoRepository extends JpaRepository<ContenidoSeccionEntity, String> { }
