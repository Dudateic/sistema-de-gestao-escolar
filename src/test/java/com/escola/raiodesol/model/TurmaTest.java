package com.escola.raiodesol.model;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TurmaTest {

    @Test
    void construtorPadraoDeveInicializarListaDeAlunosVazia() {
        Turma turma = new Turma();

        assertNotNull(turma.getAlunos());
        assertTrue(turma.getAlunos().isEmpty());
    }

    @Test
    void construtorCompletoDeveAtribuirValoresCorretamente() {
        Professor professor = new Professor();
        Turma turma = new Turma("5º Ano", 2025, professor);

        assertEquals("5º Ano", turma.getSerie());
        assertEquals(2025, turma.getAnoLetivo());
        assertEquals(professor, turma.getProfessorRegente());
        assertNotNull(turma.getAlunos());
        assertTrue(turma.getAlunos().isEmpty());
    }

    @Test
    void getSetSerie() {
        Turma turma = new Turma();
        turma.setSerie("3º Ano");

        assertEquals("3º Ano", turma.getSerie());
    }

    @Test
    void getSetAnoLetivo() {
        Turma turma = new Turma();
        turma.setAnoLetivo(2024);

        assertEquals(2024, turma.getAnoLetivo());
    }

    @Test
    void getSetProfessorRegente() {
        Turma turma = new Turma();
        Professor professor = new Professor();

        turma.setProfessorRegente(professor);

        assertEquals(professor, turma.getProfessorRegente());
    }

    @Test
    void getSetAlunos() {
        Turma turma = new Turma();
        Aluno aluno1 = new Aluno("Maria", null, 111L, "SP", 222L, new Endereco(), turma);
        Aluno aluno2 = new Aluno("João", null, 333L, "RJ", 444L, new Endereco(), turma);

        List<Aluno> lista = new ArrayList<>();
        lista.add(aluno1);
        lista.add(aluno2);

        turma.setAlunos(lista);

        assertEquals(2, turma.getAlunos().size());
        assertTrue(turma.getAlunos().contains(aluno1));
        assertTrue(turma.getAlunos().contains(aluno2));

        // garante que a lista interna é uma cópia
        lista.clear();
        assertEquals(2, turma.getAlunos().size());
    }
}
