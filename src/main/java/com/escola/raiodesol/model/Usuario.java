package com.escola.raiodesol.model;

import java.time.LocalDate;

/**
 * Representa um usuário genérico do sistema escolar.
 * Esta classe é abstrata e serve como base para classes específicas,
 * como {@link Aluno} e {@link Responsavel}.
 * Contém informações comuns a todos os usuários, como nome, data de nascimento,
 * endereço e CPF.
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de utilização em subclasses:</p>
 * <pre>
 * Endereco endereco = new Endereco("Rua X", "Bairro Y", 12345678L, "Cidade Z", "Estado W");
 * Aluno aluno = new Aluno("Maria Eduarda", LocalDate.of(2010, 5, 20),
 *                         12345678901L, "São Paulo", 98765432100L, endereco, null);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public abstract class Usuario {

    /** Nome completo do usuário. */
    private String nome;

    /** Data de nascimento do usuário. */
    private LocalDate dataNascimento;

    /** Endereço do usuário. */
    private Endereco endereco;

    /** CPF do usuário. */
    long cpf;

    /**
     * Retorna o nome do usuário.
     *
     * @return Nome completo
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome do usuário.
     *
     * @param nome Novo nome
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna a data de nascimento do usuário.
     *
     * @return Data de nascimento
     */
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    /**
     * Define a data de nascimento do usuário.
     *
     * @param dataNascimento Nova data de nascimento
     */
    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    /**
     * Retorna o endereço do usuário.
     *
     * @return Endereço
     */
    public Endereco getEndereco() {
        return endereco;
    }

    /**
     * Define o endereço do usuário.
     *
     * @param endereco Novo endereço
     */
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    /**
     * Retorna o CPF do usuário.
     *
     * @return CPF
     */
    public long getCpf() {
        return cpf;
    }

    /**
     * Define o CPF do usuário.
     *
     * @param cpf Novo CPF
     */
    public void setCpf(long cpf) {
        this.cpf = cpf;
    }
}

