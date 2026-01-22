package com.codecraft.oxifat_backend.service;

import com.codecraft.oxifat_backend.dto.ProductoDto;
import com.codecraft.oxifat_backend.entity.ProductoEntity;
import com.codecraft.oxifat_backend.exception.NotFoundException;
import com.codecraft.oxifat_backend.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // ======== CRUD ========

    @Transactional(readOnly = true)
    public List<ProductoDto> listar() {
        return productoRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductoDto obtener(long id) {
        ProductoEntity p = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado con id: " + id));
        return toDto(p);
    }

    @Transactional
    public ProductoDto crear(ProductoDto dto) {
        ProductoEntity p = new ProductoEntity();
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());     // OJO: usa Double en entidad y dto
        p.setTipo(dto.getTipo());
        p.setActivo(dto.isActivo());

        ProductoEntity guardado = productoRepository.save(p);
        return toDto(guardado);
    }

    @Transactional
    public ProductoDto actualizar(long id, ProductoDto dto) {
        ProductoEntity p = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado con id: " + id));

        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());     // OJO: usa Double en entidad y dto
        p.setTipo(dto.getTipo());
        p.setActivo(dto.isActivo());

        ProductoEntity guardado = productoRepository.save(p);
        return toDto(guardado);
    }

    @Transactional
    public void eliminar(long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    // ======== Mapper ========

    private ProductoDto toDto(ProductoEntity p) {
        ProductoDto dto = new ProductoDto();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecio(p.getPrecio());     // OJO: usa Double en entidad y dto
        dto.setTipo(p.getTipo());
        dto.setActivo(p.isActivo());
        return dto;
    }
}
