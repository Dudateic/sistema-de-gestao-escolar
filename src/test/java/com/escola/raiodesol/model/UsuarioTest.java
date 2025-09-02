package com.escola.raiodesol.model;

import com.escola.raiodesol.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    private Aluno criarAlunoTeste(Turma turma) {
        Endereco endereco = new Endereco();
        return new Aluno(
                "Aluno Teste",
                LocalDate.of(2010, 1, 1),
                12345678901L,
                "Cidade/UF",
                98765432100L,
                endereco,
                turma
        );
    }

    @Test
    void construtorCompletoDeveInicializarCorretamente() {
        Professor professor = new Professor();
        Turma turma = new Turma("1º Ano", 2025, professor);
        Aluno aluno = criarAlunoTeste(turma);
        Endereco endereco = new Endereco("Rua A", "Centro", 12345678L, "São Paulo", "SP");

        Responsavel responsavel = new Responsavel(
                List.of(aluno),
                11999999999L,
                "João Silva",
                LocalDate.of(1985, 1, 10),
                endereco,
                12345678901L
        );

        assertEquals("João Silva", responsavel.getNome());
        assertEquals(11999999999L, responsavel.getTelefone());
        assertEquals(LocalDate.of(1985, 1, 10), responsavel.getDataNascimento());
        assertEquals(endereco, responsavel.getEndereco());
        assertEquals(12345678901L, responsavel.getCpf());
        assertTrue(responsavel.getDependentes().contains(aluno));
    }

    @Test
    void construtorPadraoDeveInicializarEnderecoNaoNulo() {
        Responsavel responsavel = new Responsavel();

        assertNotNull(responsavel.getEndereco());
    }

    @Test
    void adicionarDependenteNaoNuloNemDuplicado() {
        Professor professor = new Professor();
        Turma turma = new Turma("1º Ano", 2025, professor);
        Responsavel responsavel = new Responsavel();
        Aluno aluno = criarAlunoTeste(turma);

        responsavel.addDependente(aluno);
        responsavel.addDependente(aluno); // duplicado não deve ser adicionado

        List<Aluno> dependentes = responsavel.getDependentes();
        assertEquals(1, dependentes.size());
        assertTrue(dependentes.contains(aluno));
    }

    @Test
    void adicionarDependenteNuloNaoDeveAlterarLista() {
        Responsavel responsavel = new Responsavel();

        responsavel.addDependente(null);

        assertTrue(responsavel.getDependentes().isEmpty());
    }

    @Test
    void removerDependenteExistente() {
        Professor professor = new Professor();
        Turma turma = new Turma("1º Ano", 2025, professor);
        Responsavel responsavel = new Responsavel();
        Aluno aluno = criarAlunoTeste(turma);

        responsavel.addDependente(aluno);
        responsavel.removerDependente(aluno);

        assertFalse(responsavel.getDependentes().contains(aluno));
    }

    @Test
    void removerDependenteNuloNaoDeveAlterarLista() {
        Professor professor = new Professor();
        Turma turma = new Turma("1º Ano", 2025, professor);
        Responsavel responsavel = new Responsavel();
        Aluno aluno = criarAlunoTeste(turma);

        responsavel.addDependente(aluno);
        responsavel.removerDependente(null);

        assertEquals(1, responsavel.getDependentes().size());
    }

    @Test
    void getSetTelefone() {
        Responsavel responsavel = new Responsavel();

        responsavel.setTelefone(1122334455L);

        assertEquals(1122334455L, responsavel.getTelefone());
    }
}
