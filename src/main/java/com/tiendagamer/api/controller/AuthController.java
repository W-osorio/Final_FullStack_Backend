package com.tiendagamer.api.controller;

import com.tiendagamer.api.dto.LoginRequest;
import com.tiendagamer.api.dto.LoginResponse;
import com.tiendagamer.api.dto.RegistroRequest;
import com.tiendagamer.api.dto.UserResponse;
import com.tiendagamer.api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegistroRequest request) {
        usuarioService.registrar(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = usuarioService.login(request);
        return ResponseEntity.ok(response);
    }

    // 👉 NUEVO: listar todos los usuarios (para el admin)
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }
}
