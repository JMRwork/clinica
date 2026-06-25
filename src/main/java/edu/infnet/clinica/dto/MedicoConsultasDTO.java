package edu.infnet.clinica.dto;

import edu.infnet.clinica.models.Medico;
import lombok.Data;

@Data
public class MedicoConsultasDTO {
    private Medico medico;
    private Long totalConsultas;

    public MedicoConsultasDTO(Medico medico, Long totalConsultas) {
        this.medico = medico;
        this.totalConsultas = totalConsultas;
    }

    public Medico getMedico() {
        return medico;
    }

    public Long getTotalConsultas() {
        return totalConsultas;
    }
}