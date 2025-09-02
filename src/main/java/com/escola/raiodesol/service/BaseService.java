package com.escola.raiodesol.service;

import java.util.List;

/**
 * Classe abstrata base para serviços CRUD.
 * Define os métodos essenciais que qualquer service deve implementar
 * para gerenciar uma entidade genérica e sua chave identificadora.
 *
 * <p>Esta classe não implementa persistência, apenas fornece a assinatura
 * dos métodos que os services concretos devem sobrescrever.</p>
 *
 * <p>Exemplo de implementação:</p>
 * <pre>
 * public class AlunoService extends BaseService&lt;Aluno, Long&gt; {
 *     &#64;Override
 *     public void criar(Aluno aluno) { ... }
 * }
 * </pre>
 *
 * @param <Entidade> Tipo da entidade gerenciada pelo service
 * @param <Chave> Tipo da chave da entidade (ex: CPF, ID)
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public abstract class BaseService<Entidade, Chave> {

    // ---------------- CRUD abstrato ----------------

    /**
     * Cria uma nova entidade.
     *
     * @param entidade Entidade a ser criada
     */
    public abstract void criar(Entidade entidade);

    /**
     * Atualiza uma entidade existente.
     *
     * @param entidade Entidade com dados atualizados
     */
    public abstract void atualizar(Entidade entidade);

    /**
     * Deleta uma entidade pelo seu identificador.
     *
     * @param id Identificador da entidade
     * @return true se a entidade foi removida com sucesso
     */
    public abstract boolean deletar(Chave id);

    /**
     * Busca uma entidade pelo seu identificador.
     *
     * @param id Identificador da entidade
     * @return Entidade encontrada ou null se não existir
     */
    public abstract Entidade buscarPorId(Chave id);

    /**
     * Lista todas as entidades gerenciadas pelo service.
     *
     * @return Lista de entidades
     */
    public abstract List<Entidade> listarTodos();
}

