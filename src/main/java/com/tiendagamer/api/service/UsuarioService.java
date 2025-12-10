package com.tiendagamer.api.service;

import com.tiendagamer.api.dto.LoginRequest;
import com.tiendagamer.api.dto.LoginResponse;
import com.tiendagamer.api.dto.RegistroRequest;
import com.tiendagamer.api.dto.UserResponse;

import java.util.List;

public interface UsuarioService {

    void registrar(RegistroRequest request);

    LoginResponse login(LoginRequest request);

    List<UserResponse> listarUsuarios();
}
