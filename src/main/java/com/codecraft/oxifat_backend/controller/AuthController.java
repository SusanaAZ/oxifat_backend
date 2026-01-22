package com.codecraft.oxifat_backend.controller;

import com.codecraft.oxifat_backend.dto.UsuarioDto;
import com.codecraft.oxifat_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registro")
    public UsuarioDto registro(@RequestBody UsuarioDto req) {
        return authService.registrar(req);
    }

    @PostMapping("/login")
    public UsuarioDto login(@RequestBody UsuarioDto req) {
        return authService.login(req);
    }

    @PostMapping("/admin/login")
    public UsuarioDto loginAdmin(@RequestBody UsuarioDto req) {
        return authService.loginAdmin(req);
    }
}
