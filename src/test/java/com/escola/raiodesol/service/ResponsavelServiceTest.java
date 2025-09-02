package com.escola.raiodesol.service;

import com.escola.raiodesol.controller.ResponsavelController;
import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResponsavelServiceTest {

    private ResponsavelController responsavelController;

    @BeforeEach
    void setUp() {
        // Instancia o controller
        responsavelController = new ResponsavelController();
    }

    @Test
    void salvarResponsavel_deveCriarNovoResponsavel() {
        // Testa se salvarResponsavel adiciona corretamente um responsável
        responsavelController.salvarResponsavel(
                "Joao", 12345678901L, 999999999L, LocalDate.of(1975, 5, 10),
                "Rua A", "Bairro B", 12345000L, "Cidade X", "SP"
        );

        Responsavel resp = responsavelController.buscarPorId(12345678901L);
        assertNotNull(resp);
        assertEquals("Joao", resp.getNome());
    }

    @Test
    void atualizar_deveModificarDadosDoResponsavel() {
        // Testa se atualizar altera corretamente os dados do responsável
        responsavelController.salvarResponsavel(
                "Maria", 11122233344L, 88888888L, LocalDate.of(1980, 3, 15),
                "Rua C", "Bairro D", 12345001L, "Cidade Y", "SP"
        );

        Responsavel resp = responsavelController.buscarPorId(11122233344L);
        resp.setNome("Maria Atualizada");
        responsavelController.atualizar(resp);

        Responsavel atualizado = responsavelController.buscarPorId(11122233344L);
        assertEquals("Maria Atualizada", atualizado.getNome());
    }

    @Test
    void deletar_deveRemoverResponsavel() {
        // Testa se deletar remove o responsável do sistema
        responsavelController.salvarResponsavel(
                "Carlos", 55566677788L, 77777777L, LocalDate.of(1970, 8, 20),
                "Rua E", "Bairro F", 12345002L, "Cidade Z", "SP"
        );

        Responsavel resp = responsavelController.buscarPorId(55566677788L);
        responsavelController.deletar(resp);

        Responsavel deletado = responsavelController.buscarPorId(55566677788L);
        assertNull(deletado);
    }

    @Test
    void contarResponsaveis_deveRetornarQuantidadeCorreta() {
        // Testa se contarResponsaveis retorna o total correto
        int totalInicial = responsavelController.contarResponsaveis();

        responsavelController.salvarResponsavel(
                "Ana", 99988877766L, 66666666L, LocalDate.of(1985, 12, 5),
                "Rua G", "Bairro H", 12345003L, "Cidade W", "SP"
        );

        int totalFinal = responsavelController.contarResponsaveis();
        assertEquals(totalInicial + 1, totalFinal);
    }

    @Test
    void vincularAluno_deveAssociarAlunoAResponsavel() {
        // Testa se o método vincularAluno associa corretamente um aluno ao responsável

        responsavelController.salvarResponsavel(
                "Renata", 33344455566L, 55555555L,
                LocalDate.of(1982, 7, 10), "Rua I", "Bairro J", 12345004L,
                "Cidade V", "SP"
        );

        Responsavel respSalvo = responsavelController.buscarPorId(33344455566L);
        assertNotNull(respSalvo, "Responsável deve existir no sistema após salvar");

        Endereco enderecoAluno = new Endereco("Rua Z", "Bairro K", 12345005L, "Cidade V", "SP");
        Aluno aluno = new Aluno(
                "Lucas", LocalDate.of(2010, 10, 10), 10101010101L,
                "Brasileiro", respSalvo.getCpf(), enderecoAluno, null
        );

        responsavelController.vincularAluno(respSalvo, aluno);

        assertTrue(respSalvo.getDependentes().contains(aluno),
                "O aluno deve estar na lista de dependentes do responsável");
    }
    @Test
    void listarTodos_deveRetornarListaDeResponsaveis() {
        // Testa se listarTodos retorna todos os responsáveis cadastrados
        responsavelController.salvarResponsavel(
                "Sandra", 44455566677L, 11111111L, LocalDate.of(1983, 11, 11),
                "Rua L", "Bairro M", 12345006L, "Cidade T", "SP"
        );

        List<Responsavel> todos = responsavelController.listarTodos();
        assertTrue(todos.stream().anyMatch(r -> r.getNome().equals("Sandra")));
    }

    @Test
    void buscarPorNome_deveRetornarResponsaveisFiltrados() {
        // Testa se buscarPorNome retorna apenas responsáveis cujo nome contenha o termo
        responsavelController.salvarResponsavel(
                "Fernando", 55566677788L, 22222222L, LocalDate.of(1978, 9, 9),
                "Rua N", "Bairro O", 12345007L, "Cidade S", "SP"
        );

        List<Responsavel> resultados = responsavelController.buscarPorNome("Fernando");
        assertTrue(resultados.stream().allMatch(r -> r.getNome().contains("Fernando")));
    }
}
