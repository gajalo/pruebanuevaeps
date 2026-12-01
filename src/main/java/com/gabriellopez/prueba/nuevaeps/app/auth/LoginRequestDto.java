package com.gabriellopez.prueba.nuevaeps.app.auth;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoginRequestDto {

    private String correo;
    private String password;

}
