package com.gabriellopez.prueba.nuevaeps.app.solicitud.services;

import com.gabriellopez.prueba.nuevaeps.app.auth.entities.Usuario;
import com.gabriellopez.prueba.nuevaeps.app.auth.repositories.UsuarioRepository;
import com.gabriellopez.prueba.nuevaeps.app.medicamento.entities.Medicamento;
import com.gabriellopez.prueba.nuevaeps.app.medicamento.repositories.MedicamentoRepository;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.CrearSolicitudRequestDto;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.SolicitudResponseDto;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.entities.Solicitud;
import com.gabriellopez.prueba.nuevaeps.app.solicitud.repositories.SolicitudRepository;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.awt.print.Pageable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final UsuarioRepository usuarioRepository;
    private final MedicamentoRepository medicamentoRepository;

    public SolicitudService(
            SolicitudRepository solicitudRepository,
            UsuarioRepository usuarioRepository,
            MedicamentoRepository medicamentoRepository) {
        this.solicitudRepository = solicitudRepository;
        this.usuarioRepository = usuarioRepository;
        this.medicamentoRepository = medicamentoRepository;
    }

    @Transactional
    public SolicitudResponseDto crear(
            Integer idUsuario,
            CrearSolicitudRequestDto request) {

        if (request.getIdMedicamentos() == null
                || request.getIdMedicamentos().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Selecciona al menos un medicamento"
            );
        }

        Set<Integer> idsMedicamentos =
                new HashSet<>(request.getIdMedicamentos());

        if (idsMedicamentos.size() != request.getIdMedicamentos().size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No repitas medicamentos en la solicitud"
            );
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el usuario"
                ));

        List<Medicamento> medicamentos =
                medicamentoRepository.findAllById(idsMedicamentos);

        if (medicamentos.size() != idsMedicamentos.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Uno o más medicamentos no existen"
            );
        }

        boolean hayMedicamentoNoPos = medicamentos.stream()
                .anyMatch(m -> Boolean.FALSE.equals(m.getTipoPos()));

        boolean hayTipoSinClasificar = medicamentos.stream()
                .anyMatch(m -> m.getTipoPos() == null);

        if (hayTipoSinClasificar) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hay un medicamento sin clasificación POS/NO POS"
            );
        }

        if (hayMedicamentoNoPos && faltanDatosContacto(request)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Para medicamentos NO POS debes indicar número de orden, "
                            + "dirección, teléfono y correo de contacto"
            );
        }

        Solicitud solicitud = new Solicitud();
        solicitud.setUsuario(usuario);
        solicitud.setFecha(LocalDateTime.now());
        solicitud.setMedicamentos(new HashSet<>(medicamentos));
        solicitud.setNumeroOrden(request.getNumeroOrden());
        solicitud.setDireccion(request.getDireccion());
        solicitud.setTelefono(request.getTelefono());
        solicitud.setCorreoContacto(request.getCorreoContacto());

        Solicitud guardada = solicitudRepository.save(solicitud);
        return convertirADto(guardada);
    }

    @Transactional(readOnly = true)
    public Page<SolicitudResponseDto> listarDeUsuario(
            Integer idUsuario,
            Pageable pageable) {

        return solicitudRepository
                .findByUsuario_IdUsuario(idUsuario, (org.springframework.data.domain.Pageable) pageable)
                .map(this::convertirADto);
    }

    private boolean faltanDatosContacto(CrearSolicitudRequestDto request) {
        return estaVacio(request.getNumeroOrden())
                || estaVacio(request.getDireccion())
                || estaVacio(request.getTelefono())
                || estaVacio(request.getCorreoContacto());
    }

    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private SolicitudResponseDto convertirADto(Solicitud solicitud) {
        SolicitudResponseDto dto = new SolicitudResponseDto();
        dto.setIdSolicitud(solicitud.getIdSolicitud());
        dto.setFecha(solicitud.getFecha());
        dto.setNumeroOrden(solicitud.getNumeroOrden());
        dto.setDireccion(solicitud.getDireccion());
        dto.setTelefono(solicitud.getTelefono());
        dto.setCorreoContacto(solicitud.getCorreoContacto());

        dto.setNombresMedicamentos(
                solicitud.getMedicamentos().stream()
                        .map(Medicamento::getNombreMedicamento)
                        .toList()
        );

        return dto;
    }

}
