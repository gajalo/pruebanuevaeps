package com.gabriellopez.prueba.nuevaeps.app.solicitud.entities;

import com.gabriellopez.prueba.nuevaeps.app.auth.entities.Usuario;
import com.gabriellopez.prueba.nuevaeps.app.medicamento.entities.Medicamento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "solicitud")
@Getter
@Setter
@NoArgsConstructor
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_solicitud")
    private Integer idSolicitud;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "numeroOrden", length = 50)
    private String numeroOrden;

    @Column(name = "direccion", length = 45)
    private String direccion;

    @Column(name = "telefono", length = 45)
    private String telefono;

    @Column(name = "correo_contacto", length = 45)
    private String correoContacto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "solicitud_medicamento",
            joinColumns = @JoinColumn(name = "id_solicitud"),
            inverseJoinColumns = @JoinColumn(name = "id_medicamento")
    )
    private Set<Medicamento> medicamentos = new HashSet<Medicamento>();

}
