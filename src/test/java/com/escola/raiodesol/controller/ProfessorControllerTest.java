package com.escola.raiodesol.controller;

import com.escola.raiodesol.controller.ProfessorController;
import com.escola.raiodesol.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProfessorControllerTest {

    private ProfessorController controller;
    private Turma turma;
    private Aluno aluno;

    @BeforeEach
    void setup() {
        controller = new ProfessorController();

        // Criando professor, turma e aluno para testes
        Professor professor = new Professor();
        turma = new Turma("1º Ano", 2025, professor);

        Endereco enderecoAluno = new Endereco();
        aluno = new Aluno(
                "Aluno Teste",
                LocalDate.of(2010,1,1),
                12345678901L,
                "Cidade/UF",
                98765432100L,
                enderecoAluno,
                turma
        );
    }

    @Test
    void salvarProfessorDeveCriarProfessor() {
        Professor professor = controller.salvarProfessor(
                "Prof Teste",
                12345678901L,
                11999999999L,
                LocalDate.of(1980, 5, 15),
                "Rua A", "Bairro B", 12345678L, "Cidade X", "UF", "Matemática"
        );

        assertEquals("Prof Teste", professor.getNome());
        assertEquals("Matemática", professor.getFormacao());
    }

    @Test
    void vincularAlunoDeveAdicionarAluno() {
        Professor professor = controller.salvarProfessor(
                "Prof Teste2",
                22222222222L,
                11999999988L,
                LocalDate.of(1981, 6, 10),
                "Rua B", "Bairro C", 87654321L, "Cidade Y", "UF", "Português"
        );

        controller.vincularAluno(professor, aluno);

        assertNotNull(professor.getDependentes());
        assertTrue(professor.getDependentes().contains(aluno));
    }

    @Test
    void contarProfessoresDeveRetornarValor() {
        int total = controller.contarProfessores();
        assertTrue(total >= 0); // Inicialmente deve ser zero ou mais
    }

    @Test
    void listarTodosDeveRetornarLista() {
        List<Professor> professores = controller.listarTodos();
        assertNotNull(professores);
    }

    @Test
    void buscarPorNomeDeveRetornarLista() {
        List<Professor> encontrados = controller.buscarPorNome("Prof");
        assertNotNull(encontrados);
    }
}
