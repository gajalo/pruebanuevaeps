package com.gabriellopez.prueba.nuevaeps.app.auth.repositories;

import com.gabriellopez.prueba.nuevaeps.app.auth.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}
