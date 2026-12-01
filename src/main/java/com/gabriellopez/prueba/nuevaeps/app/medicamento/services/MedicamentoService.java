package com.gabriellopez.prueba.nuevaeps.app.medicamento.services;

import com.gabriellopez.prueba.nuevaeps.app.medicamento.entities.Medicamento;
import com.gabriellopez.prueba.nuevaeps.app.medicamento.repositories.MedicamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoService(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    public List<Medicamento> listarTodos() {
        return medicamentoRepository.findAll();
    }

}
