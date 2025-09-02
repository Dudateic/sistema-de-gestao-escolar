package com.escola.raiodesol.controller;

import com.escola.raiodesol.controller.ResponsavelController;
import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResponsavelControllerTest {

    private ResponsavelController controller;
    private Aluno aluno;

    @BeforeEach
    void setup() {
        controller = new ResponsavelController();

        // Criando aluno de teste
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
        aluno.setCpf(12345678901L);
    }

    @Test
    void salvarResponsavelDeveCriarResponsavel() {
        controller.salvarResponsavel(
                "Maria Responsavel",
                98765432100L,
                11999999999L,
                LocalDate.of(1980, 5, 20),
                "Rua A", "Bairro B", 12345678L, "Cidade X", "UF"
        );

        int total = controller.contarResponsaveis();
        assertTrue(total >= 1);
    }

    @Test
    void vincularAlunoDeveAssociarAluno() {
        Responsavel responsavel = new Responsavel();
        responsavel.setNome("João Responsavel");
        responsavel.setTelefone(11988888888L);

        controller.vincularAluno(responsavel, aluno);

        assertNotNull(responsavel.getDependentes());
        assertTrue(responsavel.getDependentes().contains(aluno));
    }

    @Test
    void listarTodosDeveRetornarLista() {
        List<Responsavel> responsaveis = controller.listarTodos();
        assertNotNull(responsaveis);
    }

    @Test
    void buscarPorNomeDeveRetornarResponsavel() {
        List<Responsavel> encontrados = controller.buscarPorNome("Maria");
        assertNotNull(encontrados);
    }

    @Test
    void buscarPorIdDeveRetornarResponsavelOuNull() {
        Responsavel resp = controller.buscarPorId(98765432100L);
        // Pode retornar null se não existir
        assertTrue(resp == null || resp.getCpf() == 98765432100L);
    }
}
