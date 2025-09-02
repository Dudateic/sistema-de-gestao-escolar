package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.service.ResponsavelService;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller responsável pelas operações relacionadas a {@link Responsavel}.
 * Interage com {@link ResponsavelService} para gerenciar CRUD, vincular alunos,
 * fornecer contagens e realizar buscas por nome ou CPF.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * ResponsavelController controller = new ResponsavelController();
 * controller.salvarResponsavel("Maria", 12345678901L, 11987654321L,
 *         LocalDate.of(1975, 2, 20), "Rua X", "Bairro Y", 12345678L, "Cidade Z", "Estado W");
 * List&lt;Responsavel&gt; todos = controller.listarTodos();
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class ResponsavelController {

    private final ResponsavelService service = new ResponsavelService();

    /**
     * Cria e salva um novo responsável no sistema.
     *
     * @param nome nome completo
     * @param cpf CPF do responsável
     * @param telefone telefone do responsável
     * @param dataNascimento data de nascimento
     * @param rua rua do endereço
     * @param bairro bairro do endereço
     * @param cep CEP do endereço
     * @param cidade cidade do endereço
     * @param estado estado do endereço
     */
    public void salvarResponsavel(String nome, Long cpf, long telefone, LocalDate dataNascimento,
                                  String rua, String bairro, long cep, String cidade, String estado) {
        service.salvarResponsavel(nome, cpf, telefone, dataNascimento, rua, bairro, cep, cidade, estado);
    }

    /**
     * Atualiza os dados de um responsável existente.
     *
     * @param responsavel responsável a ser atualizado
     */
    public void atualizar(Responsavel responsavel) {
        service.atualizar(responsavel);
    }

    /**
     * Deleta um responsável e seus dependentes (alunos vinculados).
     *
     * @param responsavel responsável a ser removido
     */
    public void deletar(Responsavel responsavel) {
        service.deletarComDependentes(responsavel);
    }

    /**
     * Retorna a quantidade total de responsáveis cadastrados.
     *
     * @return total de responsáveis
     */
    public int contarResponsaveis() {
        return service.contarResponsaveis();
    }

    /**
     * Vincula um aluno a um responsável.
     *
     * @param responsavel responsável que receberá o aluno
     * @param aluno aluno a ser vinculado
     */
    public void vincularAluno(Responsavel responsavel, Aluno aluno) {
        service.vincularAluno(responsavel, aluno);
    }

    /**
     * Lista todos os responsáveis cadastrados.
     *
     * @return lista de responsáveis
     */
    public List<Responsavel> listarTodos() {
        return service.listarTodos();
    }

    /**
     * Busca um responsável pelo CPF.
     *
     * @param cpf CPF do responsável
     * @return responsável correspondente ou null se não encontrado
     */
    public Responsavel buscarPorId(Long cpf) {
        return service.buscarPorId(cpf);
    }

    /**
     * Busca responsáveis cujo nome contenha o termo informado.
     *
     * @param termo termo a ser pesquisado no nome
     * @return lista de responsáveis correspondentes
     */
    public List<Responsavel> buscarPorNome(String termo) {
        return service.buscarPorNome(termo);
    }
}
