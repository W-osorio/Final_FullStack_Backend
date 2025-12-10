package com.tiendagamer.api.controller;

import com.tiendagamer.api.model.Producto;
import com.tiendagamer.api.security.JwtUtil;
import com.tiendagamer.api.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173") // tu front, no el backend
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;
    private final JwtUtil jwtUtil;

    private void validarToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Falta el header Authorization");
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.esTokenValido(token)) {
            throw new RuntimeException("Token inválido o expirado");
        }
    }

    @GetMapping
    public List<Producto> listar() {
        return productoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> detalle(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto,
                                          @RequestHeader(value = "Authorization", required = false) String authHeader) {
        validarToken(authHeader);
        return ResponseEntity.ok(productoService.crear(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id,
                                               @RequestBody Producto producto,
                                               @RequestHeader(value = "Authorization", required = false) String authHeader) {
        validarToken(authHeader);
        return ResponseEntity.ok(productoService.actualizar(id, producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id,
                                         @RequestHeader(value = "Authorization", required = false) String authHeader) {
        validarToken(authHeader);
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
