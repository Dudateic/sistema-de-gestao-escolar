package com.escola.raiodesol.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma turma do sistema escolar.
 * Contém informações sobre série, ano letivo, professor regente
 * e lista de alunos matriculados.
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de criação de uma turma:</p>
 * <pre>
 * Professor professor = new Professor();
 * Turma turma = new Turma("5º Ano", 2025, professor);
 * Aluno aluno1 = new Aluno();
 * Aluno aluno2 = new Aluno();
 * turma.setAlunos(Arrays.asList(aluno1, aluno2));
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Turma {

    /** Série da turma (ex.: "5º Ano", "1º Ano"). */
    private String serie;

    /** Ano letivo da turma. */
    private int anoLetivo;

    /** Professor responsável pela turma. */
    private Professor professorRegente;

    /** Lista de alunos matriculados na turma. */
    private List<Aluno> alunos = new ArrayList<>();

    /**
     * Construtor padrão da classe Turma.
     * Inicializa a lista de alunos vazia.
     */
    public Turma() {
        this.alunos = new ArrayList<>();
    }

    /**
     * Construtor completo da classe Turma.
     *
     * @param serie Série da turma
     * @param anoLetivo Ano letivo da turma
     * @param professorRegente Professor responsável pela turma
     */
    public Turma(String serie, int anoLetivo, Professor professorRegente) {
        this.serie = serie;
        this.anoLetivo = anoLetivo;
        this.professorRegente = professorRegente;
    }

    /**
     * Retorna a série da turma.
     *
     * @return Série da turma
     */
    public String getSerie() {
        return serie;
    }

    /**
     * Define a série da turma.
     *
     * @param serie Nova série da turma
     */
    public void setSerie(String serie) {
        this.serie = serie;
    }

    /**
     * Retorna o ano letivo da turma.
     *
     * @return Ano letivo
     */
    public int getAnoLetivo() {
        return anoLetivo;
    }

    /**
     * Define o ano letivo da turma.
     *
     * @param anoLetivo Novo ano letivo
     */
    public void setAnoLetivo(int anoLetivo) {
        this.anoLetivo = anoLetivo;
    }

    /**
     * Retorna o professor responsável pela turma.
     *
     * @return Professor regente
     */
    public Professor getProfessorRegente() {
        return professorRegente;
    }

    /**
     * Define o professor responsável pela turma.
     *
     * @param professorRegente Novo professor regente
     */
    public void setProfessorRegente(Professor professorRegente) {
        this.professorRegente = professorRegente;
    }

    /**
     * Retorna a lista de alunos matriculados na turma.
     * Retorna a própria lista interna (modificações externas afetarão a lista).
     *
     * @return Lista de alunos
     */
    public List<Aluno> getAlunos() {
        return alunos;
    }

    /**
     * Define a lista de alunos da turma.
     * Cria uma cópia da lista fornecida para segurança.
     *
     * @param alunos Nova lista de alunos
     */
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = new ArrayList<>(alunos);
    }
}
