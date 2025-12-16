package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Aluno;
import com.google.gson.reflect.TypeToken;
import java.util.*;

/**
 * Repositório especializado para a entidade {@link Aluno}.
 * <p>
 * Implementa o padrão <b>Singleton</b> e mantém um cache em memória (Map) dos alunos
 * para acesso rápido via CPF. Estende {@link AbstractJsonRepository} para reutilizar
 * a lógica de persistência JSON.
 * </p>
 */
public class AlunoRepository extends AbstractJsonRepository<Aluno> {

    /** Instância única (Singleton) do repositório. */
    private static final AlunoRepository instance = new AlunoRepository();

    /** Cache em memória dos alunos, mapeados pelo CPF (Long) para o objeto Aluno. */
    private final Map<Long, Aluno> alunos = new HashMap<>();

    /**
     * Construtor privado. Define o arquivo como "alunos.json" e carrega os dados iniciais.
     */
    private AlunoRepository() {
        super("alunos.json", new TypeToken<List<Aluno>>() {}.getType());
        carregarDoArquivo();
    }

    /**
     * Obtém a instância única do repositório de alunos.
     *
     * @return A instância Singleton de {@link AlunoRepository}.
     */
    public static AlunoRepository getInstance() {
        return instance;
    }

    /**
     * Retorna o mapa de alunos mantido em memória.
     * Alterações neste mapa devem ser seguidas de uma chamada a {@link #salvarNoArquivo()}
     * para garantir a persistência.
     *
     * @return Map contendo os alunos indexados por CPF.
     */
    public Map<Long, Aluno> getAlunos() {
        return alunos;
    }

    /**
     * Converte o mapa da memória em uma lista e delega a gravação para a classe pai.
     */
    public void salvarNoArquivo() {
        super.salvarListaNoArquivo(new ArrayList<>(alunos.values()));
    }

    /**
     * Carrega a lista do arquivo via classe pai e popula o mapa em memória.
     * Substitui todos os dados atuais da memória pelos dados do arquivo.
     */
    public void carregarDoArquivo() {
        List<Aluno> lista = super.carregarListaDoArquivo();
        alunos.clear();
        for (Aluno a : lista) {
            alunos.put(a.getCpf(), a);
        }
    }
}