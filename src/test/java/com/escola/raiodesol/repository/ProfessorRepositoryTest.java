package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.repository.ProfessorRepository;
import org.junit.jupiter.api.*;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProfessorRepositoryTest {

    private ProfessorRepository repo;

    @BeforeEach
    void setup() {
        // Usa a instância do repositorio
        repo = ProfessorRepository.getInstance();

        // Limpa dados e garante arquivo vazio
        repo.getProfessores().clear();
        repo.salvarNoArquivo();
    }

    @AfterEach
    void cleanup() {
        // Remove arquivo de produção
        File arquivo = new File("professores.json");
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }

    @Test
    void testSalvarECarregarProfessor() {
        Professor prof = new Professor(
                null,
                11999999999L,
                "João",
                LocalDate.of(1980, 3, 20),
                new Endereco("Rua X", "Bairro Y", 12345678L, "Cidade Z", "SP"),
                "Matemática",
                12345678901L
        );

        repo.getProfessores().put(prof.getCpf(), prof);
        repo.salvarNoArquivo();

        // Carrega os dados novamente do arquivo
        repo.carregarDoArquivo();
        Map<Long, Professor> carregados = repo.getProfessores();

        assertEquals(1, carregados.size());
        assertTrue(carregados.containsKey(prof.getCpf()));
        assertEquals("João", carregados.get(prof.getCpf()).getNome());
    }

    @Test
    void testArquivoCriadoSeNaoExistir() {
        File arquivo = new File("professores.json");
        assertTrue(arquivo.exists(), "O arquivo JSON deve ser criado pelo repositório");
    }
}
