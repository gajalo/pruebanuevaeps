package com.gabriellopez.prueba.nuevaeps.app.medicamento.repositories;

import com.gabriellopez.prueba.nuevaeps.app.medicamento.entities.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicamentoRepository  extends JpaRepository<Medicamento, Integer> {

}
