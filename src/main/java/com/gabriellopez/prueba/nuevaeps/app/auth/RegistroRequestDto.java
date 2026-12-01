package com.gabriellopez.prueba.nuevaeps.app.auth;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RegistroRequestDto {

    private String nombre;
    private String correo;
    private String password;

}
