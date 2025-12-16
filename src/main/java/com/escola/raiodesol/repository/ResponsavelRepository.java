package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import com.google.gson.reflect.TypeToken;
import java.util.*;

/**
 * Repositório especializado para a entidade {@link Responsavel}.
 * <p>
 * Assim como o repositório de professores, esta classe gerencia a persistência
 * dos responsáveis pelos alunos, garantindo a integridade dos dados (como a
 * inicialização de endereços vazios) e mantendo um cache em memória.
 * </p>
 */
public class ResponsavelRepository extends AbstractJsonRepository<Responsavel> {

    /** Instância única (Singleton) do repositório. */
    private static final ResponsavelRepository instance = new ResponsavelRepository();

    /** * Cache em memória dos responsáveis.
     * Mapeia o CPF (Long) para a instância do objeto {@link Responsavel}.
     */
    private final Map<Long, Responsavel> responsaveis = new HashMap<>();

    /**
     * Construtor privado.
     * Define o arquivo como "responsaveis.json" e passa o Type correto para a classe pai.
     */
    private ResponsavelRepository() {
        super("responsaveis.json", new TypeToken<List<Responsavel>>() {}.getType());
        carregarDoArquivo();
    }

    /**
     * Obtém a instância única do repositório de responsáveis.
     *
     * @return A instância Singleton de {@link ResponsavelRepository}.
     */
    public static ResponsavelRepository getInstance() {
        return instance;
    }

    /**
     * Retorna o mapa de responsáveis em memória.
     *
     * @return Mapa indexado pelo CPF.
     */
    public Map<Long, Responsavel> getResponsavel() {
        return responsaveis;
    }

    /**
     * Converte o mapa da memória em uma lista e delega a gravação para a classe pai {@link AbstractJsonRepository}.
     */
    public void salvarNoArquivo() {
        super.salvarListaNoArquivo(new ArrayList<>(responsaveis.values()));
    }

    /**
     * Carrega a lista do arquivo JSON e atualiza o mapa em memória.
     * <p>
     * <b>Regra de Negócio:</b> Verifica se o endereço do responsável está nulo.
     * Se estiver, inicializa com um novo {@link Endereco} vazio para evitar erros de NullPointer no sistema.
     * </p>
     */
    public void carregarDoArquivo() {
        List<Responsavel> lista = super.carregarListaDoArquivo();

        responsaveis.clear();

        for (Responsavel r : lista) {
            // Garante que o endereço não seja nulo, conforme lógica original
            if (r.getEndereco() == null) {
                r.setEndereco(new Endereco());
            }
            responsaveis.put(r.getCpf(), r);
        }
    }
}