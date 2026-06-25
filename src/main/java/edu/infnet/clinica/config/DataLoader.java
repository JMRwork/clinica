package edu.infnet.clinica.config;

import edu.infnet.clinica.models.Medico;
import edu.infnet.clinica.models.Paciente;
import edu.infnet.clinica.repositories.MedicoRepository;
import edu.infnet.clinica.repositories.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataLoader(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico("Dr. Carlos", "CRM-1234", "Cardiologista"));
            medicoRepository.save(new Medico("Dra. Ana", "CRM-5678", "Ortopedista"));
        }

        if (pacienteRepository.count() == 0) {
            pacienteRepository
                    .save(new Paciente("João Silva", "111.222.333-44", LocalDate.of(1985, 5, 15), "(63) 9999-8888"));
            pacienteRepository.save(
                    new Paciente("Maria Oliveira", "555.666.777-88", LocalDate.of(1990, 8, 22), "(63) 7777-6666"));
        }
    }
}