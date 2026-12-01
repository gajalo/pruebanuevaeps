package com.gabriellopez.prueba.nuevaeps.app.auth;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthResponseDto {

    private String token;
    private String tokenType;
    private Integer idUsuario;
    private String nombre;
    private String correo;

}
