package com.tiendagamer.api.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class JwtAuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String path = request.getRequestURI();
        String method = request.getMethod();

        // Para GET dejamos pasar todo
        if ("GET".equalsIgnoreCase(method)) {
            return true;
        }

        // Solo controlamos rutas de productos
        if (!path.startsWith("/api/productos")) {
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "Token no proporcionado");
            return false;
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.esTokenValido(token)) {
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "Token inválido o expirado");
            return false;
        }

        Claims claims = jwtUtil.getClaims(token);
        String rol = (String) claims.get("rol");

        if (!"ADMIN".equalsIgnoreCase(rol)) {
            response.sendError(HttpStatus.FORBIDDEN.value(), "Acceso solo para ADMIN");
            return false;
        }

        return true;
    }
}
