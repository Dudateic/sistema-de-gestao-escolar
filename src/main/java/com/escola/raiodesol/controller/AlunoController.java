package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.*;
import com.escola.raiodesol.service.AlunoService;
import com.escola.raiodesol.service.TurmaService;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller responsável por gerenciar operações relacionadas a {@link Aluno}.
 *
 * <p>Fornece métodos para criar, atualizar, deletar e listar alunos,
 * além de vincular alunos a professores e responsáveis.</p>
 *
 * <p>Este controller interage com {@link AlunoService}, {@link TurmaService},
 * {@link ProfessorController} e {@link ResponsavelController} para garantir
 * que todas as alterações sejam validadas e persistidas corretamente.</p>
 *
 * Exemplo de uso:
 * <pre>
 * AlunoController controller = new AlunoController();
 * Aluno aluno = controller.criarAluno("Maria", LocalDate.of(2015, 5, 10), 12345678901L,
 *                                      "São Paulo", responsavel, "Rua A", "Bairro B",
 *                                      12345678L, "Cidade C", "SP", turma);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class AlunoController {

    private final ResponsavelController responsavelController = new ResponsavelController();
    private final AlunoService service = new AlunoService();
    private final TurmaService turmaController = new TurmaService();
    private ProfessorController professorController  = new ProfessorController();

    /**
     * Cria um novo aluno e vincula a um responsável e a uma turma.
     *
     * @param nome Nome do aluno
     * @param dataNascimento Data de nascimento do aluno
     * @param cpf CPF do aluno (11 dígitos)
     * @param naturalidade Naturalidade do aluno
     * @param responsavel Responsável legal do aluno
     * @param rua Rua do endereço
     * @param bairro Bairro do endereço
     * @param cep CEP do endereço
     * @param cidade Cidade do endereço
     * @param estado Estado do endereço
     * @param turmaAtual Turma na qual o aluno será matriculado
     * @return O aluno criado
     */
    public Aluno criarAluno(String nome, LocalDate dataNascimento, Long cpf, String naturalidade,
                            Responsavel responsavel, String rua, String bairro, long cep,
                            String cidade, String estado, Turma turmaAtual) {
        return service.criarAluno(nome, dataNascimento, cpf, naturalidade, responsavel, rua, bairro, cep, cidade, estado, turmaAtual);
    }

    /**
     * Vincula um aluno a um professor.
     *
     * @param professor Professor a ser vinculado
     * @param aluno Aluno a ser vinculado
     */
    public void vincularAlunoProfessor(Professor professor, Aluno aluno) {
        professorController.vincularAluno(professor, aluno);
    }

    /**
     * Vincula um aluno a um responsável.
     *
     * @param responsavel Responsável a ser vinculado
     * @param aluno Aluno a ser vinculado
     */
    public void vincularAlunoResponsavel(Responsavel responsavel, Aluno aluno) {
        responsavelController.vincularAluno(responsavel, aluno);
    }

    /**
     * Atualiza os dados de um aluno e opcionalmente altera a turma.
     *
     * @param aluno Aluno a ser atualizado
     * @param serieTurma Série da turma, se houver alteração
     */
    public void atualizarAluno(Aluno aluno, String serieTurma) {
        if (serieTurma != null && !serieTurma.isBlank()) {
            Turma turma = turmaController.buscarPorId(serieTurma);
            if (turma != null) service.matricularEmTurma(aluno, turma);
        }
        service.atualizar(aluno);
    }

    /**
     * Conta o total de alunos cadastrados.
     *
     * @return Número total de alunos
     */
    public int contarAlunos() {
        return service.contarAlunos();
    }

    /**
     * Remove um aluno e desvincula do responsável.
     *
     * @param cpf CPF do aluno
     * @param responsavel Responsável vinculado ao aluno
     * @return true se o aluno foi deletado, false caso contrário
     */
    public boolean deletarAluno(long cpf, Responsavel responsavel) {
        return service.deletar(cpf, responsavel);
    }

    /**
     * Lista todos os alunos cadastrados.
     *
     * @return Lista de alunos
     */
    public List<Aluno> listarTodos() {
        return service.listarTodos();
    }

    /**
     * Lista todos os professores cadastrados.
     *
     * @return Lista de professores
     */
    public List<Professor> listarProfessores() {
        return professorController.listarTodos();
    }

    /**
     * Busca alunos pelo nome.
     *
     * @param termo Termo de busca no nome do aluno
     * @return Lista de alunos cujo nome contém o termo
     */
    public List<Aluno> buscarPorNome(String termo) {
        return service.buscarPorNome(termo);
    }
}


/*
package com.escola.raiodesol.controller;

import com.escola.raiodesol.model.*;
import com.escola.raiodesol.service.AlunoService;
import com.escola.raiodesol.service.TurmaService;

import java.time.LocalDate;
import java.util.List;

public class AlunoController {
    private final ResponsavelController responsavelController = new ResponsavelController();
    private final AlunoService service = new AlunoService();
    private final TurmaService turmaController = new TurmaService();
    private ProfessorController professorController  = new ProfessorController();

    public Aluno criarAluno(String nome, LocalDate dataNascimento, Long cpf, String naturalidade,
                           Responsavel responsavel, String rua, String bairro, long cep, String cidade, String estado, Turma turmaAtual) {
        return service.criarAluno(nome, dataNascimento, cpf, naturalidade, responsavel, rua, bairro, cep, cidade, estado, turmaAtual);
    }

    public void vincularAlunoProfessor(Professor professor, Aluno aluno) {
        professorController.vincularAluno(professor, aluno);
    }
    public void vincularAlunoResponsavel(Responsavel responsavel, Aluno aluno) {
        responsavelController.vincularAluno(responsavel, aluno);
    }

    public void atualizarAluno(Aluno aluno, String serieTurma) {
        if (serieTurma != null && !serieTurma.isBlank()) {
            Turma turma = turmaController.buscarPorId(serieTurma);
            if (turma != null) service.matricularEmTurma(aluno, turma);
        }
        service.atualizar(aluno);
    }

    public int contarAlunos() {
        return service.contarAlunos();
    }

    public boolean deletarAluno(long cpf, Responsavel responsavel) {
        return service.deletar(cpf, responsavel);
    }

    public List<Aluno> listarTodos() {
        return service.listarTodos();
    }

    public List<Professor> listarProfessores() {return professorController.listarTodos();}

    public List<Aluno> buscarPorNome(String termo) {
        return service.buscarPorNome(termo);
    }
}
*/