package edu.infnet.clinica.services;

import org.springframework.stereotype.Service;

import edu.infnet.clinica.models.Consulta;
import edu.infnet.clinica.models.Medico;
import edu.infnet.clinica.models.Paciente;
import edu.infnet.clinica.repositories.ConsultaRepository;
import edu.infnet.clinica.repositories.MedicoRepository;
import edu.infnet.clinica.repositories.PacienteRepository;

import java.util.Optional;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository,
            MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public Consulta cadastrar(Consulta consulta) {
        Optional<Paciente> paciente = pacienteRepository.findById(consulta.getPaciente().getId());
        Optional<Medico> medico = medicoRepository.findById(consulta.getMedico().getId());

        if (paciente.isEmpty() || medico.isEmpty()) {
            throw new IllegalArgumentException("Paciente ou Médico não encontrado");
        }

        consulta.setPaciente(paciente.get());
        consulta.setMedico(medico.get());
        return consultaRepository.save(consulta);
    }
}