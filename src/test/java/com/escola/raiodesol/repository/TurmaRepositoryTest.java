package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.*;
import java.io.File;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TurmaRepositoryTest {

    private TurmaRepository repo;

    @BeforeEach
    void setup() {
        // instancia do repositorio
        repo = TurmaRepository.getInstance();

        // Limpa o arquivo e os dados existentes
        repo.salvarNoArquivo(List.of());
    }

    @AfterEach
    void cleanup() {
        // Remove o arquivo JSON após cada teste
        File arquivo = new File("turmas.json");
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }

    @Test
    void testSalvarECarregarTurma() {
        Turma turma = new Turma();
        turma.setSerie("Matemática");

        repo.salvarNoArquivo(List.of(turma));

        List<Turma> carregadas = repo.carregarDoArquivo();
        assertEquals(1, carregadas.size());
        assertEquals("Matemática", carregadas.get(0).getSerie());
    }

    @Test
    void testArquivoCriadoSeNaoExistir() {
        File arquivo = new File("turmas.json");
        assertTrue(arquivo.exists());
    }
}
