package com.escola.raiodesol.model;

import java.time.LocalDate;

/**
 * Representa um aluno do sistema escolar.
 * Esta classe herda de {@link Usuario} e contém informações específicas
 * de um aluno, como naturalidade, turma atual e CPF do responsável.
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de criação de um aluno:</p>
 * <pre>
 * Endereco endereco = new Endereco("Rua A", 123, "Cidade X", "Estado Y");
 * Turma turma = new Turma("Turma 1");
 * Aluno aluno = new Aluno("Maria Eduarda", LocalDate.of(2010, 5, 20),
 *                          12345678901L, "São Paulo", 98765432100L, endereco, turma);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Aluno extends Usuario {

    /** Naturalidade do aluno (cidade ou estado de nascimento). */
    private String naturalidade;

    /** Turma atual em que o aluno está matriculado. */
    private Turma turmaAtual;

    /** CPF do responsável pelo aluno. */
    private Long cpfResponsavel;

    /**
     * Construtor da classe Aluno.
     *
     * @param nome Nome completo do aluno
     * @param dataNascimento Data de nascimento do aluno
     * @param cpf CPF do aluno
     * @param naturalidade Naturalidade do aluno (cidade ou estado)
     * @param cpfResponsavel CPF do responsável legal do aluno
     * @param endereco Endereço do aluno; se nulo, será criado um endereço vazio
     * @param turmaAtual Turma em que o aluno está atualmente matriculado
     */
    public Aluno(String nome, LocalDate dataNascimento, Long cpf, String naturalidade,
                 long cpfResponsavel, Endereco endereco, Turma turmaAtual) {
        this.setNome(nome);
        this.setDataNascimento(dataNascimento);
        this.setCpf(cpf);
        this.setEndereco(endereco != null ? endereco : new Endereco());
        this.naturalidade = naturalidade;
        this.turmaAtual = turmaAtual;
        this.cpfResponsavel = cpfResponsavel;
    }

    /**
     * Retorna a naturalidade do aluno.
     *
     * @return Naturalidade do aluno
     */
    public String getNaturalidade() {
        return naturalidade;
    }

    /**
     * Define a naturalidade do aluno.
     *
     * @param naturalidade Nova naturalidade do aluno
     */
    public void setNaturalidade(String naturalidade) {
        this.naturalidade = naturalidade;
    }

    /**
     * Retorna a turma atual do aluno.
     *
     * @return Turma atual em que o aluno está matriculado
     */
    public Turma getTurmaAtual() {
        return turmaAtual;
    }

    /**
     * Define a turma atual do aluno.
     *
     * @param turmaAtual Nova turma do aluno
     */
    public void setTurmaAtual(Turma turmaAtual) {
        this.turmaAtual = turmaAtual;
    }

    /**
     * Retorna o CPF do responsável pelo aluno.
     *
     * @return CPF do responsável
     */
    public Long getCpfResponsavel() {
        return cpfResponsavel;
    }

    /**
     * Define o CPF do responsável pelo aluno.
     *
     * @param cpfResponsavel Novo CPF do responsável
     */
    public void setCpfResponsavel(Long cpfResponsavel) {
        this.cpfResponsavel = cpfResponsavel;
    }
}

