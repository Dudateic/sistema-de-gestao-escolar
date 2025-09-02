package com.escola.raiodesol.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um responsável legal no sistema escolar.
 * Esta classe herda de {@link Usuario} e mantém informações sobre
 * o responsável, como telefone e lista de dependentes (alunos).
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de criação de um responsável:</p>
 * <pre>
 * Endereco endereco = new Endereco("Rua C", "Bairro Z", 11223344L, "Cidade W", "Estado V");
 * List&lt;Aluno&gt; dependentes = new ArrayList&lt;&gt;();
 * Responsavel responsavel = new Responsavel(dependentes, 11988887777L, "Ana Souza",
 *                                           LocalDate.of(1975, 7, 10), endereco, 12345678901L);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Responsavel extends Usuario {

    /** Lista de alunos dependentes associados a este responsável. */
    private final List<Aluno> Dependentes = new ArrayList<>();

    /** Telefone de contato do responsável. */
    private long telefone;

    /**
     * Construtor completo da classe Responsavel.
     *
     * @param dependentes Lista de alunos dependentes; pode ser nula
     * @param telefone Telefone do responsável
     * @param nome Nome completo do responsável
     * @param dataNascimento Data de nascimento
     * @param endereco Endereço do responsável; se nulo, será criado um endereço vazio
     * @param cpf CPF do responsável
     */
    public Responsavel(List<Aluno> dependentes, long telefone, String nome,
                       LocalDate dataNascimento, Endereco endereco, long cpf) {
        super();
        this.telefone = telefone;
        this.setNome(nome);
        this.setDataNascimento(dataNascimento);
        this.setEndereco(endereco != null ? endereco : new Endereco());
        this.setCpf(cpf);
        if (dependentes != null) {
            for (Aluno a : dependentes) {
                addDependente(a);
            }
        }
    }

    /**
     * Construtor padrão da classe Responsavel.
     * Inicializa o endereço com valores padrão.
     */
    public Responsavel() {
        this.setEndereco(new Endereco());
    }

    /**
     * Adiciona um aluno como dependente do responsável.
     * Não adiciona se o aluno já estiver na lista ou for nulo.
     *
     * @param aluno Aluno a ser adicionado
     */
    public void addDependente(Aluno aluno) {
        if (aluno != null && !Dependentes.contains(aluno)) {
            Dependentes.add(aluno);
        }
    }

    /**
     * Remove um aluno da lista de dependentes.
     *
     * @param aluno Aluno a ser removido
     */
    public void removerDependente(Aluno aluno) {
        if (aluno != null) {
            Dependentes.remove(aluno);
        }
    }

    /**
     * Retorna uma cópia da lista de dependentes para segurança.
     *
     * @return Lista de alunos dependentes
     */
    public List<Aluno> getDependentes() {
        return new ArrayList<>(Dependentes);
    }

    /**
     * Retorna o telefone de contato do responsável.
     *
     * @return Telefone do responsável
     */
    public long getTelefone() {
        return telefone;
    }

    /**
     * Define o telefone de contato do responsável.
     *
     * @param telefone Novo telefone do responsável
     */
    public void setTelefone(long telefone) {
        this.telefone = telefone;
    }
}
