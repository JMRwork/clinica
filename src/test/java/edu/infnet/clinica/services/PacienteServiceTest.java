package edu.infnet.clinica.services;

import edu.infnet.clinica.models.Paciente;
import edu.infnet.clinica.repositories.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes da classe PacienteService")
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    private Paciente paciente;

    @BeforeEach
    void setUp() {
        paciente = new Paciente("João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321");
    }

    @Test
    @DisplayName("Deve cadastrar um paciente com sucesso")
    void testCadastrarPaciente() {
        // Arrange
        Paciente pacienteSalvo = new Paciente(1L, "João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15),
                "11987654321", null, null);
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(pacienteSalvo);

        // Act
        Paciente resultado = pacienteService.cadastrar(paciente);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("João Silva", resultado.getNome());
        assertEquals("123.456.789-00", resultado.getCpf());
        verify(pacienteRepository, times(1)).save(paciente);
    }

    @Test
    @DisplayName("Deve buscar paciente por ID com sucesso")
    void testBuscarPorIdExistente() {
        // Arrange
        Long id = 1L;
        Paciente pacienteBuscado = new Paciente(id, "João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15),
                "11987654321", null, null);
        when(pacienteRepository.findById(id)).thenReturn(Optional.of(pacienteBuscado));

        // Act
        Optional<Paciente> resultado = pacienteService.buscarPorId(id);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("João Silva", resultado.get().getNome());
        verify(pacienteRepository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Deve retornar Optional vazio ao buscar paciente inexistente")
    void testBuscarPorIdInexistente() {
        // Arrange
        Long id = 999L;
        when(pacienteRepository.findById(id)).thenReturn(Optional.empty());

        // Act
        Optional<Paciente> resultado = pacienteService.buscarPorId(id);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(pacienteRepository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Deve listar todos os pacientes com sucesso")
    void testListarPacientes() {
        // Arrange
        Paciente paciente1 = new Paciente(1L, "João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321",
                null, null);
        Paciente paciente2 = new Paciente(2L, "Maria Santos", "987.654.321-00", LocalDate.of(1985, 10, 25),
                "11912345678", null, null);
        List<Paciente> pacientes = List.of(paciente1, paciente2);
        when(pacienteRepository.findAll()).thenReturn(pacientes);

        // Act
        List<Paciente> resultado = pacienteService.listar();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("João Silva", resultado.get(0).getNome());
        assertEquals("Maria Santos", resultado.get(1).getNome());
        verify(pacienteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não há pacientes")
    void testListarSemPacientes() {
        // Arrange
        when(pacienteRepository.findAll()).thenReturn(List.of());

        // Act
        List<Paciente> resultado = pacienteService.listar();

        // Assert
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(pacienteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve remover paciente existente com sucesso")
    void testRemoverPacienteExistente() {
        // Arrange
        Long id = 1L;
        when(pacienteRepository.existsById(id)).thenReturn(true);
        doNothing().when(pacienteRepository).deleteById(id);

        // Act
        boolean resultado = pacienteService.remover(id);

        // Assert
        assertTrue(resultado);
        verify(pacienteRepository, times(1)).existsById(id);
        verify(pacienteRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("Deve retornar false ao tentar remover paciente inexistente")
    void testRemoverPacienteInexistente() {
        // Arrange
        Long id = 999L;
        when(pacienteRepository.existsById(id)).thenReturn(false);

        // Act
        boolean resultado = pacienteService.remover(id);

        // Assert
        assertFalse(resultado);
        verify(pacienteRepository, times(1)).existsById(id);
        verify(pacienteRepository, never()).deleteById(id);
    }
}
