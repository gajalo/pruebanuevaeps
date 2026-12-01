package com.gabriellopez.prueba.nuevaeps.app.medicamento.controllers;

import com.gabriellopez.prueba.nuevaeps.app.medicamento.entities.Medicamento;
import com.gabriellopez.prueba.nuevaeps.app.medicamento.services.MedicamentoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }

    @GetMapping
    public List<Medicamento> listarTodos() {
        return medicamentoService.listarTodos();
    }

}
