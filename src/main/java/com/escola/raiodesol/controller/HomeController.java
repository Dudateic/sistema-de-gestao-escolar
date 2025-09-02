package com.escola.raiodesol.controller;

import java.util.List;

/**
 * Controller responsável por fornecer informações gerais do sistema,
 * como totais de alunos, turmas, professores e responsáveis,
 * além de listar atividades recentes.
 *
 * <p>Interage com os controllers de {@link AlunoController}, {@link TurmaController},
 * {@link ProfessorController} e {@link ResponsavelController} para coletar os dados.</p>
 *
 * Exemplo de uso:
 * <pre>
 * HomeController home = new HomeController();
 * int totalAlunos = home.getTotalAlunos();
 * List<String> atividades = home.getAtividadesRecentes();
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class HomeController {

    private final AlunoController alunoController = new AlunoController();
    private final TurmaController turmaController = new TurmaController();
    private final ProfessorController professorController = new ProfessorController();
    private final ResponsavelController responsavelController = new ResponsavelController();

    /**
     * Retorna o total de alunos cadastrados no sistema.
     *
     * @return número total de alunos
     */
    public int getTotalAlunos() {
        return alunoController.contarAlunos();
    }

    /**
     * Retorna o total de turmas cadastradas no sistema.
     *
     * @return número total de turmas
     */
    public int getTotalTurmas() {
        return turmaController.contarTodasTurmas();
    }

    /**
     * Retorna o total de professores cadastrados no sistema.
     *
     * @return número total de professores
     */
    public int getTotalProfessores() {
        return professorController.contarProfessores();
    }

    /**
     * Retorna o total de responsáveis cadastrados no sistema.
     * Inclui professores que possuem dependentes.
     *
     * @return número total de responsáveis
     */
    public int getTotalResponsaveis() {
        return responsavelController.contarResponsaveis() + professorController.contarProfessoresDependentes();
    }

    /**
     * Retorna uma lista de atividades recentes do sistema.
     *
     * @return lista de strings com descrições das atividades
     */
    public List<String> getAtividadesRecentes() {
        return List.of("");
    }
}
