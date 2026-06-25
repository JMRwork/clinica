package edu.infnet.clinica.repositories;

import edu.infnet.clinica.dto.MedicoConsultasDTO;
import edu.infnet.clinica.models.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    // Query Method derivado: buscar consultas por médico ordenadas por data
    List<Consulta> findByMedicoIdOrderByDataConsultaDesc(Long medicoId);

    // Query personalizada para top médicos por quantidade de consultas
    @Query("SELECT new edu.infnet.clinica.dto.MedicoConsultasDTO(m, COUNT(c)) " +
            "FROM Medico m LEFT JOIN m.consultas c " +
            "GROUP BY m " +
            "ORDER BY COUNT(c) DESC")
    List<MedicoConsultasDTO> countConsultasByMedico();
}