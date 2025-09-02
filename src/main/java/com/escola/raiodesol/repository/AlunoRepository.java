package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Aluno;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.*;

/**
 * Repositório em memória para {@link Aluno} com persistência em arquivo JSON.
 * Implementa o padrão Singleton, garantindo uma única instância de repositório.
 * Fornece métodos para salvar e carregar alunos do arquivo e gerenciar a lista em memória.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * AlunoRepository repo = AlunoRepository.getInstance();
 * Map&lt;Long, Aluno&gt; alunos = repo.getAlunos();
 * repo.salvarNoArquivo();
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class AlunoRepository {

    /** Instância única do repositório (Singleton). */
    private static final AlunoRepository instancia = new AlunoRepository();

    /** Mapa de alunos em memória, indexado pelo CPF. */
    private final Map<Long, Aluno> alunos = new HashMap<>();

    /** Caminho do arquivo JSON para persistência dos alunos. */
    private final String caminhoArquivo = "alunos.json";

    /** Gson configurado para serialização e desserialização de alunos. */
    private final Gson gson;

    /**
     * Construtor privado que inicializa o Gson e garante o arquivo JSON.
     * Também carrega os alunos do arquivo.
     */
    private AlunoRepository() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, type, context) ->
                        LocalDate.parse(json.getAsString()))
                .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, type, context) ->
                        new JsonPrimitive(src.toString()))
                .create();

        garantirArquivo();
        carregarDoArquivo();
    }

    /**
     * Retorna a instância única do repositório.
     *
     * @return Instância singleton do {@link AlunoRepository}
     */
    public static AlunoRepository getInstance() {
        return instancia;
    }

    /**
     * Retorna o mapa de alunos em memória.
     *
     * @return Mapa de alunos, indexado pelo CPF
     */
    public Map<Long, Aluno> getAlunos() {
        return alunos;
    }

    /**
     * Salva todos os alunos em memória no arquivo JSON.
     */
    public void salvarNoArquivo() {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            List<Aluno> lista = new ArrayList<>(alunos.values());
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carrega os alunos do arquivo JSON para a memória.
     * Limpa o mapa atual antes de carregar os dados.
     */
    public void carregarDoArquivo() {
        try (FileReader reader = new FileReader(caminhoArquivo)) {
            Type tipoLista = new TypeToken<List<Aluno>>() {}.getType();
            List<Aluno> lista = gson.fromJson(reader, tipoLista);
            alunos.clear();
            if (lista != null) {
                for (Aluno a : lista) {
                    alunos.put(a.getCpf(), a);
                }
            }
        } catch (IOException e) {
            // arquivo não encontrado ou erro de leitura; ignora
        }
    }

    /**
     * Garante que o arquivo JSON exista.
     * Se não existir, cria um arquivo vazio com a lista atual de alunos.
     */
    private void garantirArquivo() {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            salvarNoArquivo();
        }
    }
}