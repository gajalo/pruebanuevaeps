package com.gabriellopez.prueba.nuevaeps.app.auth.controllers;

import com.gabriellopez.prueba.nuevaeps.app.auth.AuthResponseDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.LoginRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.RegistroRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> registrar(
            @RequestBody RegistroRequestDto request) {
        AuthResponseDto respuesta = authService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> iniciarSesion(
            @RequestBody LoginRequestDto request) {
        AuthResponseDto respuesta = authService.iniciarSesion(request);
        return ResponseEntity.ok(respuesta);
    }

}
