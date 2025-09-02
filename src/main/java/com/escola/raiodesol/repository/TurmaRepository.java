package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Turma;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositório em memória para {@link Turma} com persistência em arquivo JSON.
 * Implementa o padrão Singleton, garantindo uma única instância no sistema.
 * Fornece métodos para salvar e carregar turmas do arquivo JSON.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * TurmaRepository repo = TurmaRepository.getInstance();
 * List&lt;Turma&gt; turmas = repo.carregarDoArquivo();
 * repo.salvarNoArquivo(turmas);
 * </pre>
 *
 * Singleton simples, não mantém lista em memória, apenas persiste e recupera do JSON.
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class TurmaRepository {

    /** Instância única do repositório (Singleton). */
    private static final TurmaRepository instancia = new TurmaRepository();

    /** Caminho do arquivo JSON para persistência das turmas. */
    private final String caminhoArquivo = "turmas.json";

    /** Gson configurado para serialização e desserialização de turmas. */
    private final Gson gson;

    /**
     * Construtor privado que inicializa o Gson e garante a existência do arquivo JSON.
     */
    private TurmaRepository() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, type, context) ->
                        LocalDate.parse(json.getAsString()))
                .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, type, context) ->
                        new JsonPrimitive(src.toString()))
                .create();

        garantirArquivo();
    }

    /**
     * Retorna a instância única do repositório.
     *
     * @return Instância singleton do {@link TurmaRepository}
     */
    public static TurmaRepository getInstance() {
        return instancia;
    }

    /**
     * Salva a lista de turmas fornecida no arquivo JSON.
     *
     * @param lista Lista de turmas a ser salva
     */
    public void salvarNoArquivo(List<Turma> lista) {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carrega a lista de turmas do arquivo JSON.
     *
     * @return Lista de turmas; se o arquivo não existir ou estiver vazio, retorna lista vazia
     */
    public List<Turma> carregarDoArquivo() {
        try (FileReader reader = new FileReader(caminhoArquivo)) {
            Type tipoLista = new TypeToken<List<Turma>>() {}.getType();
            List<Turma> lista = gson.fromJson(reader, tipoLista);
            if (lista == null) return new ArrayList<>();
            return lista;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    /**
     * Garante que o arquivo JSON exista. Se não existir, cria um arquivo vazio.
     */
    private void garantirArquivo() {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            salvarNoArquivo(new ArrayList<>());
        }
    }
}

