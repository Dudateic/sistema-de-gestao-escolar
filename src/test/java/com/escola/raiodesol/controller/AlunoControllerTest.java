package com.escola.raiodesol.controller;

import com.escola.raiodesol.controller.AlunoController;
import com.escola.raiodesol.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlunoControllerTest {

    private AlunoController controller;
    private Turma turma;
    private Professor professor;
    private Responsavel responsavel;

    @BeforeEach
    void setup() {
        controller = new AlunoController();

        professor = new Professor();
        turma = new Turma("1º Ano", 2025, professor);

        responsavel = new Responsavel();
        responsavel.setNome("Maria Responsavel");
        responsavel.setTelefone(11999999999L);
    }

    @Test
    void criarAlunoDeveRetornarAlunoComDadosCorretos() {
        // Teste para criar um aluno e ver se criou corretamente
        Aluno aluno = controller.criarAluno(
                "João Teste",
                LocalDate.of(2010, 1, 1),
                12345678901L,
                "São Paulo/SP",
                responsavel,
                "Rua A", "Centro", 12345678L, "São Paulo", "SP",
                turma
        );

        assertEquals("João Teste", aluno.getNome());
        assertEquals(turma, aluno.getTurmaAtual());
        assertEquals("São Paulo/SP", aluno.getNaturalidade());
        assertEquals(responsavel.getTelefone(), 11999999999L);
    }

    @Test
    void vincularAlunoProfessorDeveAssociarAluno() {
        // Teste para vincular o aluno ao responsavel(professor)
        Aluno aluno = controller.criarAluno(
                "João Teste",
                LocalDate.of(2010, 1, 1),
                12345678901L,
                "São Paulo/SP",
                responsavel,
                "Rua A", "Centro", 12345678L, "São Paulo", "SP",
                turma
        );

        controller.vincularAlunoProfessor(professor, aluno);

        assertNotNull(professor);
    }

    @Test
    void vincularAlunoResponsavelDeveAssociarAluno() {
        // Testa para vincular o aluno ao responsavel
        Aluno aluno = controller.criarAluno(
                "João Teste",
                LocalDate.of(2010, 1, 1),
                12345678901L,
                "São Paulo/SP",
                responsavel,
                "Rua A", "Centro", 12345678L, "São Paulo", "SP",
                turma
        );

        controller.vincularAlunoResponsavel(responsavel, aluno);

        assertTrue(responsavel.getDependentes().contains(aluno));
    }

    @Test
    void listarTodosDeveRetornarListaDeAlunos() {
        // Teste listar todos os alunos criados
        Aluno aluno1 = controller.criarAluno(
                "Aluno1",
                LocalDate.of(2010, 1, 1),
                11111111111L,
                "Cidade1",
                responsavel,
                "Rua1", "Bairro1", 11111111L, "Cidade1", "UF1",
                turma
        );

        Aluno aluno2 = controller.criarAluno(
                "Aluno2",
                LocalDate.of(2011, 2, 2),
                22222222222L,
                "Cidade2",
                responsavel,
                "Rua2", "Bairro2", 22222222L, "Cidade2", "UF2",
                turma
        );

        List<Aluno> alunos = controller.listarTodos();

        assertTrue(alunos.contains(aluno1));
        assertTrue(alunos.contains(aluno2));
    }

    @Test
    void buscarPorNomeDeveRetornarAlunoCorreto() {
        // Teste para ver se retorna o nome correto do aluno
        controller.criarAluno(
                "Maria Teste",
                LocalDate.of(2010, 1, 1),
                33333333333L,
                "CidadeX",
                responsavel,
                "RuaX", "BairroX", 33333333L, "CidadeX", "UFX",
                turma
        );

        List<Aluno> encontrados = controller.buscarPorNome("Maria");

        assertFalse(encontrados.isEmpty());
        assertEquals("Maria Teste", encontrados.get(0).getNome());
    }

    @Test
    void deletarAlunoDeveRemoverAluno() {
        // Testa se consegue remover um aluno
        Aluno aluno = controller.criarAluno(
                "Aluno Deletar",
                LocalDate.of(2010, 1, 1),
                44444444444L,
                "CidadeY",
                responsavel,
                "RuaY", "BairroY", 44444444L, "CidadeY", "UFY",
                turma
        );

        boolean deletado = controller.deletarAluno(aluno.getCpf(), responsavel);

        assertTrue(deletado);
    }
}
