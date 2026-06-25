package edu.infnet.clinica.services;

import org.springframework.stereotype.Service;

import edu.infnet.clinica.dto.MedicoConsultasDTO;
import edu.infnet.clinica.models.Medico;
import edu.infnet.clinica.repositories.ConsultaRepository;
import edu.infnet.clinica.repositories.MedicoRepository;

import java.util.List;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;
    private final ConsultaRepository consultaRepository;

    public MedicoService(MedicoRepository medicoRepository, ConsultaRepository consultaRepository) {
        this.medicoRepository = medicoRepository;
        this.consultaRepository = consultaRepository;
    }

    public Medico cadastrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public List<MedicoConsultasDTO> medicosComMaisConsultas() {
        return consultaRepository.countConsultasByMedico();
    }
}