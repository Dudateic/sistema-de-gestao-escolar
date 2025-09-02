package com.escola.raiodesol.service;

import com.escola.raiodesol.model.*;
import org.junit.jupiter.api.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TurmaServiceTest {

    private TurmaService turmaService;
    private Turma turma1;
    private Turma turma2;
    private Professor professor;
    private Aluno aluno;

    @BeforeEach
    public void setup() {
        // Inicializa objetos antes de cada teste
        turmaService = new TurmaService();

        professor = new Professor(null, 12345678901L, "João Silva",
                LocalDate.of(1980, 5, 20), null, "Matemática", 99999999L);

        aluno = new Aluno("Maria", LocalDate.of(2012, 3, 10),
                55566677788L, "Cidade X", 11122233344L, null, null);

        turma1 = new Turma("1º Ano", 2025, professor);
        turma2 = new Turma("2º Ano", 2025, professor);
    }

    @Test
    @Order(1)
    void criarTurma_deveAdicionarTurma() {
        // Testa se criar adiciona a turma ao serviço
        turmaService.criar(turma1);
        assertEquals(1, turmaService.contarTodasTurmas());
    }

    @Test
    @Order(2)
    void adicionarAluno_deveAssociarAlunoATurma() {
        // Testa se adicionar aluno associa corretamente à turma e atualiza turmaAtual no aluno
        turmaService.criar(turma1);
        turmaService.addAluno(turma1, aluno);

        assertTrue(turma1.getAlunos().contains(aluno));
        assertEquals(turma1, aluno.getTurmaAtual());
    }

    @Test
    @Order(3)
    void alunoEmOutraTurma_deveDetectarPresencaDoAluno() {
        // Testa se o método alunoEmOutraTurma identifica corretamente se aluno já está em outra turma
        turmaService.criar(turma1);
        turmaService.criar(turma2);
        turmaService.addAluno(turma1, aluno);

        assertFalse(turmaService.alunoEmOutraTurma(aluno, turma2));
        assertTrue(turmaService.alunoEmOutraTurma(aluno, turma1));
    }

    @Test
    @Order(4)
    void salvarTurma_deveDetectarDuplicidade() {
        // Testa se salvarTurma detecta duplicidade de turma, professor ou aluno
        turmaService.criar(turma1);
        turmaService.criar(turma2);

        turmaService.addAluno(turma1, aluno);
        String resultado = turmaService.salvarTurma(turma2, null);

        assertEquals("Erro: Turma duplicada, professor ou aluno já cadastrado em outra turma.", resultado);
        assertFalse(turma2.getAlunos().contains(aluno));
    }

    @Test
    @Order(5)
    void removerAluno_deveRemoverAlunoDaTurma() {
        // Testa se removerAluno remove corretamente da turma e zera turmaAtual no aluno
        turmaService.criar(turma1);
        turmaService.addAluno(turma1, aluno);

        turmaService.removerAluno(turma1, aluno);

        assertFalse(turma1.getAlunos().contains(aluno));
        assertNull(aluno.getTurmaAtual());
    }

    @Test
    @Order(6)
    void deletarTurma_deveRemoverTurmaDoServico() {
        // Testa se deletar remove a turma do serviço
        turmaService.criar(turma1);
        turmaService.criar(turma2);

        assertTrue(turmaService.deletar(turma1));
        assertEquals(1, turmaService.contarTodasTurmas());
    }

    @Test
    @Order(7)
    void listarTurmas_deveRetornarTodasTurmas() {
        // Testa se listarTodos retorna corretamente todas as turmas existentes
        turmaService.criar(turma2);

        List<Turma> turmas = turmaService.listarTodos();
        assertTrue(turmas.contains(turma2));
    }
}
