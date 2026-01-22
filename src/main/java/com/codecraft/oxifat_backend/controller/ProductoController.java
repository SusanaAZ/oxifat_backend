package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.ProductoDto;
import com.codecraft.oxifat_backend.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<ProductoDto> listar() {
        return productoService.listar();
    }

    @PostMapping
    public ProductoDto crear(@RequestBody ProductoDto dto) {
        return productoService.crear(dto);
    }

    @PutMapping("/{id}")
    public ProductoDto actualizar(@PathVariable long id, @RequestBody ProductoDto dto) {
        return productoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable long id) {
        productoService.eliminar(id);
    }
}
