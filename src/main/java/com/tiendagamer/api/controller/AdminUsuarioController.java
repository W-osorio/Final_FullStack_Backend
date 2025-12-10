package com.tiendagamer.api.controller;

import com.tiendagamer.api.dto.UserResponse;
import com.tiendagamer.api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/admin/usuarios")
@RequiredArgsConstructor
public class AdminUsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public List<UserResponse> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }
}
