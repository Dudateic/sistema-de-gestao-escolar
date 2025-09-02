package com.escola.raiodesol.service;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Responsavel;

import java.time.LocalDate;

/**
 * Classe utilitária para validação de dados e entidades do sistema.
 *
 * <p>Fornece métodos para validar textos, CPF, telefone, datas de nascimento,
 * além de métodos específicos para as entidades {@link Aluno} e {@link Responsavel}.</p>
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * if (!Validador.cpfValido(12345678901L)) {
 *     throw new IllegalArgumentException("CPF inválido");
 * }
 * Validador.validarAluno(aluno);
 * </pre>
 *
 * <p>Inclui métodos auxiliares para checagem de condições e lançamento de exceções.</p>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class Validador {

    /**
     * Verifica se um texto é válido (não nulo, não vazio e dentro de limites de tamanho).
     *
     * @param texto Texto a ser validado
     * @param min Tamanho mínimo permitido
     * @param max Tamanho máximo permitido
     * @return true se válido, false caso contrário
     */
    public static boolean textoValido(String texto, int min, int max) {
        return texto != null && !texto.isBlank() && texto.length() >= min && texto.length() <= max;
    }

    /**
     * Verifica se um CPF contém exatamente 11 dígitos numéricos.
     *
     * @param cpf CPF a ser validado
     * @return true se válido, false caso contrário
     */
    public static boolean cpfValido(Long cpf) {
        if (cpf == null) return false;
        String str = String.valueOf(cpf);
        return str.matches("\\d{11}");
    }

    /**
     * Verifica se um telefone possui 10 ou 11 dígitos (fixo ou celular).
     *
     * @param telefone Telefone a ser validado
     * @return true se válido, false caso contrário
     */
    public static boolean telefoneValido(Long telefone) {
        if (telefone == null) return false;
        String str = String.valueOf(telefone);
        return str.matches("\\d{10,11}");
    }

    /**
     * Verifica se uma data de nascimento é válida (não nula e anterior à data atual).
     *
     * @param data Data de nascimento
     * @return true se válida, false caso contrário
     */
    public static boolean dataNascimentoValida(LocalDate data) {
        return data != null && data.isBefore(LocalDate.now());
    }

    /**
     * Valida todos os campos obrigatórios de um {@link Aluno}.
     *
     * @param aluno Aluno a ser validado
     * @throws IllegalArgumentException se algum campo for inválido
     */
    public static void validarAluno(Aluno aluno) {
        if (aluno == null) throw new IllegalArgumentException("Aluno não pode ser nulo");
        if (!textoValido(aluno.getNome(), 3, 999))
            throw new IllegalArgumentException("Nome do aluno deve ter entre 3 e 999 caracteres");
        if (!cpfValido(aluno.getCpf()))
            throw new IllegalArgumentException("CPF do aluno inválido (11 dígitos obrigatórios)");
        if (!dataNascimentoValida(aluno.getDataNascimento()))
            throw new IllegalArgumentException("Data de nascimento inválida");
        if (aluno.getEndereco() != null) {
            validar(textoValido(aluno.getEndereco().getRua(), 1, 100), "Rua inválida");
            validar(textoValido(aluno.getEndereco().getBairro(), 1, 50), "Bairro inválido");
            validar(textoValido(aluno.getEndereco().getCidade(), 1, 50), "Cidade inválida");
            validar(textoValido(aluno.getEndereco().getEstado(), 2, 50), "Estado inválido");
            validar(aluno.getEndereco().getCep() > 0, "CEP inválido");
        }
    }

    /**
     * Valida todos os campos obrigatórios de um {@link Responsavel}.
     *
     * @param responsavel Responsável a ser validado
     * @throws IllegalArgumentException se algum campo for inválido
     */
    public static void validarResponsavel(Responsavel responsavel) {
        if (responsavel == null) throw new IllegalArgumentException("Responsável não pode ser nulo");
        if (!textoValido(responsavel.getNome(), 3, 999))
            throw new IllegalArgumentException("Nome do responsável deve ter entre 3 e 999 caracteres");
        if (!cpfValido(responsavel.getCpf()))
            throw new IllegalArgumentException("CPF do responsável inválido");
        if (!telefoneValido(responsavel.getTelefone()))
            throw new IllegalArgumentException("Telefone inválido (10 ou 11 dígitos)");
        if (!dataNascimentoValida(responsavel.getDataNascimento()))
            throw new IllegalArgumentException("Data de nascimento inválida");
        if (responsavel.getEndereco() != null) {
            validar(textoValido(responsavel.getEndereco().getRua(), 1, 100), "Rua inválida");
            validar(textoValido(responsavel.getEndereco().getBairro(), 1, 50), "Bairro inválido");
            validar(textoValido(responsavel.getEndereco().getCidade(), 1, 50), "Cidade inválida");
            validar(textoValido(responsavel.getEndereco().getEstado(), 2, 50), "Estado inválido");
            validar(responsavel.getEndereco().getCep() > 0, "CEP inválido");
        }
    }

    /**
     * Lança uma exceção caso a condição seja falsa.
     *
     * @param condicao Condição a ser testada
     * @param mensagemErro Mensagem da exceção
     * @throws IllegalArgumentException se a condição for falsa
     */
    public static void validar(boolean condicao, String mensagemErro) {
        if (!condicao) throw new IllegalArgumentException(mensagemErro);
    }
}

