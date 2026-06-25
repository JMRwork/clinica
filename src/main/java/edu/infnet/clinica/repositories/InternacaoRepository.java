package edu.infnet.clinica.repositories;

import edu.infnet.clinica.models.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
}