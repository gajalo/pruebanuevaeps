package com.gabriellopez.prueba.nuevaeps.app.solicitud.repositories;

import com.gabriellopez.prueba.nuevaeps.app.solicitud.entities.Solicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer> {

    Page<Solicitud> findByUsuario_IdUsuario(
            Integer idUsuario,
            Pageable pageable
    );
}
