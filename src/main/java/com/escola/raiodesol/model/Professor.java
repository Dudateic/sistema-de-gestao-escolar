package com.escola.raiodesol.model;

import java.time.LocalDate;
import java.util.List;

/**
 * Representa um professor do sistema escolar.
 * Esta classe herda de {@link Responsavel} e contém informações específicas
 * de um professor, como formação acadêmica e turma regente.
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de criação de um professor:</p>
 * <pre>
 * Endereco endereco = new Endereco("Rua B", "Bairro Y", 87654321L, "Cidade Z", "Estado W");
 * List&lt;Aluno&gt; dependentes = new ArrayList&lt;&gt;();
 * Professor professor = new Professor(dependentes, 11999999999L, "João Silva",
 *                                     LocalDate.of(1980, 3, 15), endereco, "Licenciatura em Matemática", 12345678901L);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Professor extends Responsavel {

    /** Formação acadêmica do professor (ex.: Licenciatura, Mestrado, etc.). */
    private String formacao;

    /** Turma em que o professor atua como regente. */
    private Turma turmaRegente;

    /**
     * Construtor completo da classe Professor.
     *
     * @param dependentes Lista de alunos dependentes (se houver)
     * @param telefone Telefone do professor
     * @param nome Nome completo do professor
     * @param dataNascimento Data de nascimento do professor
     * @param endereco Endereço do professor
     * @param formacao Formação acadêmica do professor
     * @param cpf CPF do professor
     */
    public Professor(List<Aluno> dependentes, long telefone, String nome,
                     LocalDate dataNascimento, Endereco endereco, String formacao, long cpf) {
        super(dependentes, telefone, nome, dataNascimento, endereco, cpf);
        this.formacao = formacao;
    }

    /**
     * Construtor padrão da classe Professor.
     * Inicializa todos os atributos com valores padrão.
     */
    public Professor() {
        super();
        this.setEndereco(new Endereco());
    }

    /**
     * Retorna a formação acadêmica do professor.
     *
     * @return Formação acadêmica
     */
    public String getFormacao() {
        return formacao;
    }

    /**
     * Define a formação acadêmica do professor.
     *
     * @param formacao Nova formação acadêmica
     */
    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    /**
     * Retorna a turma em que o professor atua como regente.
     *
     * @return Turma regente
     */
    public Turma getTurmaRegente() {
        return turmaRegente;
    }

    /**
     * Define a turma em que o professor atua como regente.
     *
     * @param turmaRegente Nova turma regente
     */
    public void setTurmaRegente(Turma turmaRegente) {
        this.turmaRegente = turmaRegente;
    }
}
