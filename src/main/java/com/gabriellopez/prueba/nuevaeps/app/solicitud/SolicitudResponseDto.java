package com.gabriellopez.prueba.nuevaeps.app.solicitud;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class SolicitudResponseDto {

    private Integer idSolicitud;
    private LocalDateTime fecha;
    private List<String> nombresMedicamentos;
    private String numeroOrden;
    private String direccion;
    private String telefono;
    private String correoContacto;

}
