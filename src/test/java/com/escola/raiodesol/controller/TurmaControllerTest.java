package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TurmaControllerTest {

    private TurmaController turmaController;
    private Turma turma;
    private Aluno aluno;
    private Professor professor;

    @BeforeEach
    void setup() {
        turmaController = new TurmaController();

        // Criando turma, aluno e professor
        turma = new Turma();
        turma.setSerie("3º Ano");
        turma.setAnoLetivo(2025);

        Aluno aluno = new Aluno(
                "Maria",
                LocalDate.of(2010, 1, 1),
                12345678901L,
                "Cidade/UF",
                98765432100L,
                new Endereco(),
                null // turmaAtual
        );
        aluno.setNome("Aluno Teste");

        professor = new Professor();
        professor.setNome("Prof Teste");
    }

    @Test
    void salvarTurmaDeveRetornarMensagem() {
        String msg = turmaController.salvarTurma(turma, null);
        assertNotNull(msg);
    }

    @Test
    void listarTurmasDeveRetornarLista() {
        List<Turma> turmas = turmaController.listarTurmas();
        assertNotNull(turmas);
    }

    @Test
    void contarTodasTurmasDeveRetornarZeroOuMais() {
        int total = turmaController.contarTodasTurmas();
        assertTrue(total >= 0);
    }

    @Test
    void removerAlunoDaTurmaDeveFuncionar() {
        turmaController.removerAlunoDaTurma(turma, aluno);
        assertFalse(turma.getAlunos().contains(aluno));
    }

    @Test
    void alunoEmOutraTurmaDeveRetornarFalseInicialmente() {
        boolean emOutra = turmaController.alunoEmOutraTurma(aluno, turma);
        assertFalse(emOutra);
    }

    @Test
    void existeProfessorEmOutraTurmaDeveRetornarFalseInicialmente() {
        boolean existe = turmaController.existeProfessorEmOutraTurma(professor, turma);
        assertFalse(existe);
    }
}
