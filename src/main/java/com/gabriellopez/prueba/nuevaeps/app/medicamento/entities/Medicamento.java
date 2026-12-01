package com.gabriellopez.prueba.nuevaeps.app.medicamento.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medicamento")
@Getter
@Setter
@NoArgsConstructor
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicamento")
    private Integer idMedicamento;

    @Column(name = "nombre", length = 45)
    private String nombreMedicamento;

    @Column(name = "tipo_pos")
    private Boolean tipoPos; // true POS / false NO POS

}
