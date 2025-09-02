package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.repository.AlunoRepository;
import org.junit.jupiter.api.*;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AlunoRepositoryTest {

    private AlunoRepository repo;

    @BeforeEach
    void setup() {
        // Usa o singleton do repositório
        repo = AlunoRepository.getInstance();

        // Limpa os dados existentes e garante arquivo vazio
        repo.getAlunos().clear();
        repo.salvarNoArquivo();
    }

    @AfterEach
    void cleanup() {
        // Remove o arquivo JSON após cada teste
        File arquivo = new File("alunos.json");
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }

    @Test
    void testSalvarECarregarAluno() {
        // Cria um aluno de teste
        Aluno aluno = new Aluno(
                "Maria",
                LocalDate.of(2010, 5, 10),
                12345678901L,
                "Cidade Nascimento",
                99999999999L,
                new Endereco("Rua A", "Bairro B", 12345678L, "Cidade C", "SP"),
                null
        );

        // Adiciona ao Map do repositório e salva no arquivo
        repo.getAlunos().put(aluno.getCpf(), aluno);
        repo.salvarNoArquivo();

        // Carrega os dados do arquivo novamente
        repo.carregarDoArquivo();
        Map<Long, Aluno> alunosCarregados = repo.getAlunos();

        // Verifica se o aluno foi salvo e carregado corretamente
        assertEquals(1, alunosCarregados.size());
        assertTrue(alunosCarregados.containsKey(aluno.getCpf()));
        assertEquals("Maria", alunosCarregados.get(aluno.getCpf()).getNome());
    }

    @Test
    void testArquivoCriadoSeNaoExistir() {
        File arquivo = new File("alunos.json");
        assertTrue(arquivo.exists(), "O arquivo JSON deve ser criado pelo repositório");
    }
}
