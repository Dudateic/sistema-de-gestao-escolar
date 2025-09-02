package com.escola.raiodesol.model;

/**
 * Representa um endereço físico de um usuário ou aluno no sistema escolar.
 * Contém informações de rua, bairro, CEP, cidade e estado.
 * Segue o padrão MVC: Model = dados e regras de negócio.
 *
 * <p>Exemplo de criação de um endereço:</p>
 * <pre>
 * Endereco endereco = new Endereco("Rua A", "Bairro X", 12345678L, "Cidade Y", "Estado Z");
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Endereco {

    /** Nome da rua do endereço. */
    private String rua;

    /** Nome do bairro do endereço. */
    private String bairro;

    /** Código postal (CEP) do endereço. */
    private long cep;

    /** Cidade do endereço. */
    private String cidade;

    /** Estado do endereço. */
    private String estado;

    /**
     * Construtor completo da classe Endereco.
     *
     * @param rua Rua do endereço
     * @param bairro Bairro do endereço
     * @param cep Código postal (CEP)
     * @param cidade Cidade
     * @param estado Estado
     */
    public Endereco(String rua, String bairro, long cep, String cidade, String estado) {
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
    }

    /**
     * Construtor padrão da classe Endereco.
     * Cria um endereço com todos os campos vazios ou zero.
     */
    public Endereco() {
        this.rua = "";
        this.bairro = "";
        this.cep = 0;
        this.cidade = "";
        this.estado = "";
    }

    /**
     * Retorna a rua do endereço.
     *
     * @return Rua do endereço
     */
    public String getRua() {
        return rua;
    }

    /**
     * Define a rua do endereço.
     *
     * @param rua Nova rua do endereço
     */
    public void setRua(String rua) {
        this.rua = rua;
    }

    /**
     * Retorna o bairro do endereço.
     *
     * @return Bairro do endereço
     */
    public String getBairro() {
        return bairro;
    }

    /**
     * Define o bairro do endereço.
     *
     * @param bairro Novo bairro do endereço
     */
    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    /**
     * Retorna o CEP do endereço.
     *
     * @return Código postal (CEP)
     */
    public long getCep() {
        return cep;
    }

    /**
     * Define o CEP do endereço.
     *
     * @param cep Novo código postal
     */
    public void setCep(long cep) {
        this.cep = cep;
    }

    /**
     * Retorna a cidade do endereço.
     *
     * @return Cidade
     */
    public String getCidade() {
        return cidade;
    }

    /**
     * Define a cidade do endereço.
     *
     * @param cidade Nova cidade
     */
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    /**
     * Retorna o estado do endereço.
     *
     * @return Estado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Define o estado do endereço.
     *
     * @param estado Novo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
