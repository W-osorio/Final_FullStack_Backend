package com.tiendagamer.api.service.imp;

import com.tiendagamer.api.dto.LoginRequest;
import com.tiendagamer.api.dto.LoginResponse;
import com.tiendagamer.api.dto.RegistroRequest;
import com.tiendagamer.api.dto.UserResponse;
import com.tiendagamer.api.model.Usuario;
import com.tiendagamer.api.repository.UsuarioRepository;
import com.tiendagamer.api.security.JwtUtil;
import com.tiendagamer.api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil; // ⬅️ inyectamos JwtUtil

    @Override
    public void registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword()); // aún sin encriptar
        usuario.setRol("USER");

        usuarioRepository.save(usuario);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!usuario.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        boolean esAdmin = "ADMIN".equalsIgnoreCase(usuario.getRol());

        String token = jwtUtil.generarToken(usuario);

        return new LoginResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                esAdmin,
                token
        );
    }

    @Override
    public List<UserResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(u -> new UserResponse(
                        u.getId(),
                        u.getNombre(),
                        u.getEmail(),
                        u.getRol()
                ))
                .collect(Collectors.toList());
    }
}
