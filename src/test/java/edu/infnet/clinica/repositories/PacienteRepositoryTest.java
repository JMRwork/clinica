package edu.infnet.clinica.repositories;

import edu.infnet.clinica.models.Paciente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@DisplayName("Testes da classe PacienteRepository")
class PacienteRepositoryTest {

    @Autowired
    private PacienteRepository pacienteRepository;

    private Paciente paciente;

    @BeforeEach
    void setUp() {
        paciente = new Paciente("João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321");
    }

    @Test
    @Transactional
    @DisplayName("Deve salvar um paciente com sucesso")
    void testSalvarPaciente() {
        // Act
        Paciente pacienteSalvo = pacienteRepository.save(paciente);

        // Assert
        assertNotNull(pacienteSalvo);
        assertNotNull(pacienteSalvo.getId());
        assertEquals("João Silva", pacienteSalvo.getNome());
        assertEquals("123.456.789-00", pacienteSalvo.getCpf());
        assertEquals("11987654321", pacienteSalvo.getTelefone());
    }

    @Test
    @Transactional
    @DisplayName("Deve buscar paciente por ID com sucesso")
    void testBuscarPorId() {
        // Arrange
        Paciente pacienteSalvo = pacienteRepository.save(paciente);

        // Act
        Optional<Paciente> resultado = pacienteRepository.findById(pacienteSalvo.getId());

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("João Silva", resultado.get().getNome());
        assertEquals("123.456.789-00", resultado.get().getCpf());
    }

    @Test
    @DisplayName("Deve retornar Optional vazio ao buscar ID inexistente")
    void testBuscarPorIdInexistente() {
        // Act
        Optional<Paciente> resultado = pacienteRepository.findById(999L);

        // Assert
        assertTrue(resultado.isEmpty());
    }

    @Test
    @Transactional
    @DisplayName("Deve listar todos os pacientes com sucesso")
    void testListarTodosPacientes() {
        // Arrange
        Paciente paciente1 = new Paciente("João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321");
        Paciente paciente2 = new Paciente("Maria Santos", "987.654.321-00", LocalDate.of(1985, 10, 25), "11912345678");
        pacienteRepository.save(paciente1);
        pacienteRepository.save(paciente2);

        // Act
        List<Paciente> resultado = pacienteRepository.findAll();

        // Assert
        assertNotNull(resultado);
        assertEquals(4, resultado.size()); // Já existem 2 pacientes no banco de dados devido ao DataLoader
        assertTrue(resultado.stream().anyMatch(p -> p.getNome().equals("João Silva")));
        assertTrue(resultado.stream().anyMatch(p -> p.getNome().equals("Maria Santos")));
    }

    @Test
    @Transactional
    @DisplayName("Deve atualizar paciente com sucesso")
    void testAtualizarPaciente() {
        // Arrange
        Paciente pacienteSalvo = pacienteRepository.save(paciente);
        pacienteSalvo.setNome("João Silva Atualizado");
        pacienteSalvo.setTelefone("11999999999");

        // Act
        Paciente pacienteAtualizado = pacienteRepository.save(pacienteSalvo);

        // Assert
        assertEquals("João Silva Atualizado", pacienteAtualizado.getNome());
        assertEquals("11999999999", pacienteAtualizado.getTelefone());
    }

    @Test
    @Transactional
    @DisplayName("Deve deletar paciente com sucesso")
    void testDeletarPaciente() {
        // Arrange
        Paciente pacienteSalvo = pacienteRepository.save(paciente);
        Long id = pacienteSalvo.getId();

        // Act
        pacienteRepository.deleteById(id);
        Optional<Paciente> resultado = pacienteRepository.findById(id);

        // Assert
        assertTrue(resultado.isEmpty());
    }

    @Test
    @DisplayName("Deve retornar true ao verificar existência de paciente")
    void testExistsPaciente() {
        // Arrange
        Paciente pacienteSalvo = pacienteRepository.save(paciente);

        // Act
        boolean existe = pacienteRepository.existsById(pacienteSalvo.getId());

        // Assert
        assertTrue(existe);
    }

    @Test
    @DisplayName("Deve retornar false ao verificar existência de paciente inexistente")
    void testExistsPacienteInexistente() {
        // Act
        boolean existe = pacienteRepository.existsById(999L);

        // Assert
        assertFalse(existe);
    }

    @Test
    @Transactional
    @DisplayName("Deve contar número de pacientes com sucesso")
    void testContarPacientes() {
        // Arrange
        pacienteRepository.save(new Paciente("João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321"));
        pacienteRepository
                .save(new Paciente("Maria Santos", "987.654.321-00", LocalDate.of(1985, 10, 25), "11912345678"));

        // Act
        long total = pacienteRepository.count();

        // Assert
        assertEquals(4, total); // Já existem 2 pacientes no banco de dados devido ao DataLoader
    }
}
