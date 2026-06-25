package edu.infnet.clinica.controllers;

import edu.infnet.clinica.models.Paciente;
import edu.infnet.clinica.services.PacienteService;
import tools.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PacienteController.class)
@DisplayName("Testes da classe PacienteController")
class PacienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PacienteService pacienteService;

    private Paciente paciente;

    @BeforeEach
    void setUp() {
        paciente = new Paciente(1L, "João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321", null,
                null);
    }

    @Test
    @DisplayName("Deve cadastrar um paciente com POST /pacientes")
    void testCadastrarPaciente() throws Exception {
        // Arrange
        when(pacienteService.cadastrar(any(Paciente.class))).thenReturn(paciente);

        // Act & Assert
        mockMvc.perform(post("/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(
                        new Paciente("João Silva", "123.456.789-00", LocalDate.of(1990, 5, 15), "11987654321"))))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nome", is("João Silva")))
                .andExpect(jsonPath("$.cpf", is("123.456.789-00")))
                .andExpect(jsonPath("$.telefone", is("11987654321")));

        verify(pacienteService, times(1)).cadastrar(any(Paciente.class));
    }

    @Test
    @DisplayName("Deve buscar paciente por ID com GET /pacientes/{id}")
    void testBuscarPorId() throws Exception {
        // Arrange
        when(pacienteService.buscarPorId(1L)).thenReturn(Optional.of(paciente));

        // Act & Assert
        mockMvc.perform(get("/pacientes/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nome", is("João Silva")))
                .andExpect(jsonPath("$.cpf", is("123.456.789-00")))
                .andExpect(jsonPath("$.telefone", is("11987654321")));

        verify(pacienteService, times(1)).buscarPorId(1L);
    }

    @Test
    @DisplayName("Deve retornar 404 ao buscar paciente inexistente")
    void testBuscarPorIdNaoEncontrado() throws Exception {
        // Arrange
        when(pacienteService.buscarPorId(999L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/pacientes/999"))
                .andDo(print())
                .andExpect(status().isNotFound());

        verify(pacienteService, times(1)).buscarPorId(999L);
    }

    @Test
    @DisplayName("Deve listar todos os pacientes com GET /pacientes")
    void testListarPacientes() throws Exception {
        // Arrange
        Paciente paciente2 = new Paciente(2L, "Maria Santos", "987.654.321-00", LocalDate.of(1985, 10, 25),
                "11912345678", null, null);
        List<Paciente> pacientes = List.of(paciente, paciente2);
        when(pacienteService.listar()).thenReturn(pacientes);

        // Act & Assert
        mockMvc.perform(get("/pacientes"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].nome", is("João Silva")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].nome", is("Maria Santos")));

        verify(pacienteService, times(1)).listar();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não há pacientes")
    void testListarSemPacientes() throws Exception {
        // Arrange
        when(pacienteService.listar()).thenReturn(List.of());

        // Act & Assert
        mockMvc.perform(get("/pacientes"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));

        verify(pacienteService, times(1)).listar();
    }

    @Test
    @DisplayName("Deve remover paciente com DELETE /pacientes/{id}")
    void testRemoverPaciente() throws Exception {
        // Arrange
        when(pacienteService.remover(1L)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/pacientes/1"))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(pacienteService, times(1)).remover(1L);
    }

    @Test
    @DisplayName("Deve retornar 404 ao remover paciente inexistente")
    void testRemoverPacienteNaoEncontrado() throws Exception {
        // Arrange
        when(pacienteService.remover(999L)).thenReturn(false);

        // Act & Assert
        mockMvc.perform(delete("/pacientes/999"))
                .andDo(print())
                .andExpect(status().isNotFound());

        verify(pacienteService, times(1)).remover(999L);
    }

    @Test
    @DisplayName("Deve retornar 400 ao cadastrar paciente sem nome")
    void testCadastrarPacienteSemNome() throws Exception {
        // Arrange
        String jsonInvalido = "{\"cpf\": \"123.456.789-00\", \"dataNascimento\": \"1990-05-15\"}";

        // Act & Assert
        mockMvc.perform(post("/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonInvalido))
                .andDo(print())
                .andExpect(status().isBadRequest());

        verify(pacienteService, never()).cadastrar(any(Paciente.class));
    }

    @Test
    @DisplayName("Deve retornar 400 ao cadastrar paciente sem data de nascimento")
    void testCadastrarPacienteSemDataNascimento() throws Exception {
        // Arrange
        String jsonInvalido = "{\"nome\": \"João Silva\", \"cpf\": \"123.456.789-00\"}";

        // Act & Assert
        mockMvc.perform(post("/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonInvalido))
                .andDo(print())
                .andExpect(status().isBadRequest());

        verify(pacienteService, never()).cadastrar(any(Paciente.class));
    }
}
