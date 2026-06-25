package edu.infnet.clinica.repositories;

import edu.infnet.clinica.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}