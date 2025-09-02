package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import com.escola.raiodesol.service.ProfessorService;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller responsável pelas operações relacionadas a {@link Professor}.
 * Interage com {@link ProfessorService} para gerenciar CRUD, vincular alunos e turmas,
 * além de fornecer contagens e buscas de professores.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * ProfessorController controller = new ProfessorController();
 * Professor prof = controller.salvarProfessor("João", 12345678901L, 11987654321L,
 *         LocalDate.of(1980, 5, 12), "Rua A", "Bairro B", 12345678L, "Cidade C", "Estado D", "Matemática");
 * List<Professor> todos = controller.listarTodos();
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class ProfessorController {

    private final ProfessorService service = new ProfessorService();

    /**
     * Cria e salva um novo professor no sistema.
     *
     * @param nome nome completo do professor
     * @param cpf CPF do professor
     * @param telefone telefone do professor
     * @param dataNascimento data de nascimento
     * @param rua rua do endereço
     * @param bairro bairro do endereço
     * @param cep CEP do endereço
     * @param cidade cidade do endereço
     * @param estado estado do endereço
     * @param formacao formação acadêmica do professor
     * @return professor criado
     */
    public Professor salvarProfessor(String nome, Long cpf, long telefone, LocalDate dataNascimento,
                                     String rua, String bairro, long cep, String cidade, String estado, String formacao){
        return service.salvarProfessor(nome, cpf, telefone, dataNascimento, rua, bairro, cep, cidade, estado, formacao);
    }

    /**
     * Persiste um professor existente.
     *
     * @param professor professor a ser criado
     */
    public void criar(Professor professor) {
        service.criar(professor);
    }

    /**
     * Atualiza os dados de um professor.
     *
     * @param professor professor a ser atualizado
     */
    public void atualizar(Professor professor) {
        service.atualizar(professor);
    }

    /**
     * Deleta um professor e seus dependentes (alunos vinculados).
     *
     * @param professor professor a ser removido
     */
    public void deletar(Professor professor) {
        service.deletarComDependentes(professor);
    }

    /**
     * Vincula um aluno a um professor.
     *
     * @param professor professor que receberá o aluno
     * @param aluno aluno a ser vinculado
     */
    public void vincularAluno(Professor professor, Aluno aluno) {
        service.vincularAluno(professor, aluno);
    }

    /**
     * Vincula uma turma ao professor como regente.
     *
     * @param professor professor que será regente
     * @param turma turma a ser vinculada
     */
    public void vincularTurma(Professor professor, Turma turma) {
        service.vincularTurma(professor, turma);
    }

    /**
     * Retorna a quantidade total de professores cadastrados.
     *
     * @return total de professores
     */
    public int contarProfessores() {
        return service.contarProfessores();
    }

    /**
     * Retorna a quantidade de professores que possuem dependentes (alunos vinculados).
     *
     * @return número de professores com dependentes
     */
    public int contarProfessoresDependentes() {
        return service.contarProfessorDependentes();
    }

    /**
     * Lista todos os professores cadastrados.
     *
     * @return lista de professores
     */
    public List<Professor> listarTodos() {
        return service.listarTodos();
    }

    /**
     * Busca professores cujo nome contenha o termo informado.
     *
     * @param termo termo a ser pesquisado no nome do professor
     * @return lista de professores correspondentes
     */
    public List<Professor> buscarPorNome(String termo) {
        return service.buscarPorNome(termo);
    }
}
