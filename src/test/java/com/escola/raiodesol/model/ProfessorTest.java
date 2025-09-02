package com.escola.raiodesol.model;

import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class ProfessorTest {

    @Test
    void construtorCompletoDeveInicializarCorretamente() {
        Endereco endereco = new Endereco("Rua X", "Centro", 12345678L, "São Paulo", "SP");

        Professor professor = new Professor(
                Collections.emptyList(), // sem dependentes
                11987654321L,           // telefone
                "Carlos Silva",         // nome
                LocalDate.of(1980, 5, 20), // nascimento
                endereco,
                "Matemática",           // formação
                12345678901L            // CPF
        );

        assertEquals("Carlos Silva", professor.getNome());
        assertEquals(11987654321L, professor.getTelefone());
        assertEquals(LocalDate.of(1980, 5, 20), professor.getDataNascimento());
        assertEquals(endereco, professor.getEndereco());
        assertEquals("Matemática", professor.getFormacao());
        assertEquals(12345678901L, professor.getCpf());
    }

    @Test
    void construtorPadraoDeveInicializarEnderecoNaoNulo() {
        Professor professor = new Professor();

        assertNotNull(professor.getEndereco());
        assertEquals("", professor.getEndereco().getRua()); // valor default
    }

    @Test
    void getSetFormacao() {
        Professor professor = new Professor();
        professor.setFormacao("História");

        assertEquals("História", professor.getFormacao());
    }

    @Test
    void getSetTurmaRegente() {
        Professor professor = new Professor();
        Turma turma = new Turma();
        professor.setTurmaRegente(turma);

        assertEquals(turma, professor.getTurmaRegente());
    }
}
