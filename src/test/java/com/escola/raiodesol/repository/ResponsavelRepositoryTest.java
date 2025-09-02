package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.model.Endereco;
import org.junit.jupiter.api.*;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ResponsavelRepositoryTest {

    private ResponsavelRepository repo;

    @BeforeEach
    void setup() {
        // instancia do repositorio
        repo = ResponsavelRepository.getInstance();

        // Limpa os dados existentes
        repo.getResponsavel().clear();
        repo.salvarNoArquivo();
    }

    @AfterEach
    void cleanup() {
        // Limpa arquivo JSON após cada teste
        File arquivo = new File("responsaveis.json");
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }

    @Test
    void testSalvarECarregarResponsavel() {
        Responsavel resp = new Responsavel(null, 11999999999L, "Maria",
                LocalDate.of(1975, 5, 15),
                new Endereco("Rua A", "Bairro B", 12345678L, "Cidade C", "SP"),
                12345678901L);

        repo.getResponsavel().put(resp.getCpf(), resp);
        repo.salvarNoArquivo();

        // Recarrega os dados do arquivo
        repo.carregarDoArquivo();
        Map<Long, Responsavel> carregados = repo.getResponsavel();

        assertEquals(1, carregados.size());
        assertTrue(carregados.containsKey(resp.getCpf()));
        assertEquals("Maria", carregados.get(resp.getCpf()).getNome());
    }

    @Test
    void testArquivoCriadoSeNaoExistir() {
        File arquivo = new File("responsaveis.json");
        assertTrue(arquivo.exists());
    }
}
