package edu.infnet.clinica.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.infnet.clinica.dto.MedicoConsultasDTO;
import edu.infnet.clinica.models.Medico;
import edu.infnet.clinica.services.MedicoService;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<Medico> cadastrar(@Valid @RequestBody Medico medico) {
        Medico salvo = medicoService.cadastrar(medico);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public List<Medico> listar() {
        return medicoService.listar();
    }

    @GetMapping("/top-consultas")
    public List<MedicoConsultasDTO> topMedicosPorConsultas() {
        return medicoService.medicosComMaisConsultas();
    }
}