package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import com.escola.raiodesol.service.TurmaService;

import java.util.List;

/**
 * Controller responsável pelas operações relacionadas a {@link Turma}.
 * Interage com {@link TurmaService} para criar, atualizar, listar,
 * deletar turmas e gerenciar alunos e professores vinculados.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * TurmaController controller = new TurmaController();
 * Turma turma = new Turma("5º Ano", 2025, professor);
 * controller.salvarTurma(turma, null);
 * List&lt;Turma&gt; todas = controller.listarTurmas();
 * </pre>
 *
 * @author Maria
 * @version 1.0
 * @since 2025-09-01
 */
public class TurmaController {

    private final TurmaService service = new TurmaService();

    /**
     * Cria ou atualiza uma turma.
     *
     * @param turma objeto Turma a ser salvo
     * @param chaveAntiga chave antiga da turma (para atualização)
     * @return mensagem de erro ou string vazia se sucesso
     */
    public String salvarTurma(Turma turma, String chaveAntiga) {
        return service.salvarTurma(turma, chaveAntiga);
    }

    /**
     * Remove uma turma do sistema.
     *
     * @param turma turma a ser removida
     */
    public void removerTurma(Turma turma) {
        if (turma != null) {
            service.deletar(turma);
        }
    }

    /**
     * Lista todas as turmas cadastradas.
     *
     * @return lista de turmas
     */
    public List<Turma> listarTurmas() {
        return service.listarTodos();
    }

    /**
     * Conta todas as turmas cadastradas.
     *
     * @return quantidade de turmas
     */
    public int contarTodasTurmas() {
        return service.contarTodasTurmas();
    }

    /**
     * Remove um aluno de uma turma específica.
     *
     * @param turma turma da qual o aluno será removido
     * @param aluno aluno a ser removido
     */
    public void removerAlunoDaTurma(Turma turma, Aluno aluno) {
        service.removerAluno(turma, aluno);
    }

    /**
     * Verifica se um aluno já está em outra turma diferente da atual.
     *
     * @param aluno aluno a ser verificado
     * @param turmaAtual turma atual do aluno
     * @return true se o aluno está em outra turma, false caso contrário
     */
    public boolean alunoEmOutraTurma(Aluno aluno, Turma turmaAtual) {
        return service.alunoEmOutraTurma(aluno, turmaAtual);
    }

    /**
     * Verifica se um professor já é regente em outra turma diferente da atual.
     *
     * @param professor professor a ser verificado
     * @param turmaAtual turma atual do professor
     * @return true se o professor está em outra turma, false caso contrário
     */
    public boolean existeProfessorEmOutraTurma(Professor professor, Turma turmaAtual) {
        return service.existeProfessorEmOutraTurma(professor, turmaAtual);
    }
}
