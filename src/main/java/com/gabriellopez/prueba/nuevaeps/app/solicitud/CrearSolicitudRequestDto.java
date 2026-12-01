package com.gabriellopez.prueba.nuevaeps.app.solicitud;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CrearSolicitudRequestDto {

    private List<Integer> idMedicamentos;
    private String numeroOrden;
    private String direccion;
    private String telefono;
    private String correoContacto;

}
