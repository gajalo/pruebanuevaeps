package com.gabriellopez.prueba.nuevaeps.app.auth.services;

import com.gabriellopez.prueba.nuevaeps.app.auth.AuthResponseDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.LoginRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.RegistroRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.auth.entities.Usuario;
import com.gabriellopez.prueba.nuevaeps.app.auth.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            TokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Transactional
    public AuthResponseDto registrar(RegistroRequestDto request) {
        if (request.getNombre() == null || request.getNombre().isBlank()
                || request.getCorreo() == null || request.getCorreo().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nombre, correo y contraseña son obligatorios"
            );
        }

        if (usuarioRepository.existsByCorreo(request.getCorreo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un usuario con ese correo"
            );
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());

        // Se guarda el hash, nunca la contraseña original.
        usuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return crearRespuesta(usuarioGuardado);
    }

    public AuthResponseDto iniciarSesion(LoginRequestDto request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Correo o contraseña incorrectos"
                ));

        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPasswordHash())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Correo o contraseña incorrectos"
            );
        }

        return crearRespuesta(usuario);
    }

    private AuthResponseDto crearRespuesta(Usuario usuario) {
        AuthResponseDto respuesta = new AuthResponseDto();
        respuesta.setToken(tokenService.generarToken(usuario));
        respuesta.setTokenType("Bearer");
        respuesta.setIdUsuario(usuario.getIdUsuario());
        respuesta.setNombre(usuario.getNombre());
        respuesta.setCorreo(usuario.getCorreo());
        return respuesta;
    }

}
