package com.escola.raiodesol.model;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {

    @Test
    void construtorDeveAtribuirValoresCorretamente() {
        // Testa se atribuiu corretamente ao construir o Aluno
        Endereco endereco = new Endereco();
        Professor professor = new Professor();
        Turma turma = new Turma("3º Ano", 2025, professor);

        Aluno aluno = new Aluno(
                "Maria Silva",
                LocalDate.of(2010, 5, 15),
                12345678901L,
                "São Paulo/SP",
                98765432100L,
                endereco,
                turma
        );

        assertEquals("Maria Silva", aluno.getNome());
        assertEquals(LocalDate.of(2010, 5, 15), aluno.getDataNascimento());
        assertEquals(12345678901L, aluno.getCpf());
        assertEquals("São Paulo/SP", aluno.getNaturalidade());
        assertEquals(98765432100L, aluno.getCpfResponsavel());
        assertEquals(endereco, aluno.getEndereco());
        assertEquals(turma, aluno.getTurmaAtual());
    }

    @Test
    void getSetNaturalidade() {
        // Testa para ver se armazenou corretamente a naturalidade após alterações
        Professor professor = new Professor();
        Turma turma = new Turma("1º Ano", 2025, professor);

        Aluno aluno = new Aluno("João", LocalDate.now(), 11111111111L,
                "Curitiba/PR", 22222222222L, new Endereco(), turma);

        aluno.setNaturalidade("Porto Alegre/RS");

        assertEquals("Porto Alegre/RS", aluno.getNaturalidade());
    }

    @Test
    void getSetTurmaAtual() {
        // Testa para ver se esta armazenando a turma corretamente após alterações
        Professor professor = new Professor();
        Turma turmaInicial = new Turma("2º Ano", 2024, professor);

        Aluno aluno = new Aluno("Ana", LocalDate.now(), 33333333333L,
                "Recife/PE", 44444444444L, new Endereco(), turmaInicial);

        Turma novaTurma = new Turma("3º Ano", 2025, professor);
        aluno.setTurmaAtual(novaTurma);

        assertEquals(novaTurma, aluno.getTurmaAtual());
    }

    @Test
    void getSetCpfResponsavel() {
        // Testa para ver se esta armazenando o responsavel corretamente após alterações
        Professor professor = new Professor();
        Turma turma = new Turma("4º Ano", 2025, professor);

        Aluno aluno = new Aluno("Pedro", LocalDate.now(), 55555555555L,
                "Fortaleza/CE", 66666666666L, new Endereco(), turma);

        aluno.setCpfResponsavel(99999999999L);

        assertEquals(99999999999L, aluno.getCpfResponsavel());
    }

    @Test
    void construtorDeveCriarEnderecoVazioSeNulo() {
        // Testa o construtor criando um endereço vazio (null)
        Professor professor = new Professor();
        Turma turma = new Turma("5º Ano", 2025, professor);

        Aluno aluno = new Aluno("Lucas", LocalDate.now(), 77777777777L,
                "Salvador/BA", 88888888888L, null, turma);

        assertNotNull(aluno.getEndereco());
    }
}
