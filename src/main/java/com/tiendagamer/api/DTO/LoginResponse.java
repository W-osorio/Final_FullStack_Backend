package com.tiendagamer.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private Long id;
    private String nombre;
    private String email;
    private String rol;
    private boolean admin;
    private String token;
}
