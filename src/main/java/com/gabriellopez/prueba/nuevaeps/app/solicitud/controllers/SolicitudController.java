package com.gabriellopez.prueba.nuevaeps.app.solicitud.controllers;

import com.gabriellopez.prueba.nuevaeps.app.solicitud.CrearSolicitudRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.SolicitudResponseDto;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.services.SolicitudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public ResponseEntity<SolicitudResponseDto> crear(
            @RequestBody CrearSolicitudRequestDto request,
            @AuthenticationPrincipal Jwt jwt) {

        Integer idUsuario =
                ((Number) jwt.getClaim("idUsuario")).intValue();

        SolicitudResponseDto respuesta =
                solicitudService.crear(idUsuario, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    public Page<SolicitudResponseDto> listar(
            @AuthenticationPrincipal Jwt jwt,
            @PageableDefault(
                    size = 10,
                    sort = "fecha",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        Integer idUsuario =
                ((Number) jwt.getClaim("idUsuario")).intValue();

        return solicitudService.listarDeUsuario(idUsuario, (java.awt.print.Pageable) pageable);
    }

}
