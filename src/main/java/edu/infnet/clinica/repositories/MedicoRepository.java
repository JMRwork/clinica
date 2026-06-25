package edu.infnet.clinica.repositories;

import edu.infnet.clinica.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
}