package com.escola.raiodesol.service;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlunoServiceTest {

    private AlunoService alunoService;
    private Responsavel responsavel;
    private Turma turma;

    @BeforeEach
    void setup() {
        alunoService = new AlunoService();

        responsavel = new Responsavel();
        responsavel.setNome("Responsável Teste");
        responsavel.setCpf(12345678901L);

        turma = new Turma();
        turma.setSerie("3º Ano");
        turma.setAnoLetivo(2025);
    }

    @Test
    void criarAlunoDeveFuncionar() {
        Aluno aluno = alunoService.criarAluno(
                "Aluno Teste",
                LocalDate.of(2015, 5, 10),
                98765432100L,
                "Cidade X",
                responsavel,
                "Rua A",
                "Bairro B",
                12345678,
                "Cidade X",
                "Estado Y",
                turma
        );

        Aluno encontrado = alunoService.buscarPorId(aluno.getCpf());

        assertNotNull(encontrado);
        assertEquals("Aluno Teste", encontrado.getNome());
        assertEquals(turma, encontrado.getTurmaAtual());
        assertTrue(responsavel.getDependentes().contains(encontrado));
        assertTrue(turma.getAlunos().contains(encontrado));
    }

    @Test
    void listarTodosDeveRetornarAlunos() {

        alunoService.criarAluno(
                "Aluno Lista",
                LocalDate.of(2016, 6, 15),
                11223344556L,
                "Cidade Y",
                responsavel,
                "Rua B",
                "Bairro C",
                87654321,
                "Cidade Y",
                "Estado Z",
                turma
        );

        List<Aluno> alunos = alunoService.listarTodos();
        assertNotNull(alunos);
        assertTrue(alunos.size() >= 1);
    }

    @Test
    void contarAlunosDeveFuncionar() {
        int totalInicial = alunoService.contarAlunos();
        assertEquals(0, totalInicial);

        alunoService.criarAluno(
                "Aluno Contagem",
                LocalDate.of(2017, 7, 20),
                22334455667L,
                "Cidade Z",
                responsavel,
                "Rua C",
                "Bairro D",
                12312312,
                "Cidade Z",
                "Estado X",
                turma
        );

        int totalFinal = alunoService.contarAlunos();
        assertEquals(1, totalFinal);
    }
}
