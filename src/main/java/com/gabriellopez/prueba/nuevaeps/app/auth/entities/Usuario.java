package com.gabriellopez.prueba.nuevaeps.app.auth.entities;

import com.gabriellopez.prueba.nuevaeps.app.solicitud.entities.Solicitud;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private int idUsuario;

    @Column(name = "nombre", length = 45)
    private String nombre;

    @Column(name = "correo", length = 100)
    private String correo;

    @Column(name = "passwordHash", length = 150)
    private String passwordHash;

    @OneToMany(mappedBy = "usuario")
    private List<Solicitud> solicitudes = new ArrayList<>();

}
