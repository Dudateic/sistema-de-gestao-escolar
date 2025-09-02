package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Repositório em memória para {@link Professor} com persistência em arquivo JSON.
 * Implementa o padrão Singleton, garantindo uma única instância no sistema.
 * Fornece métodos para salvar e carregar professores do arquivo e gerenciar
 * a lista em memória.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * ProfessorRepository repo = ProfessorRepository.getInstance();
 * Map&lt;Long, Professor&gt; professores = repo.getProfessores();
 * repo.salvarNoArquivo();
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class ProfessorRepository {

    /** Instância única do repositório (Singleton). */
    private static final ProfessorRepository instancia = new ProfessorRepository();

    /** Mapa de professores em memória, indexado pelo CPF. */
    private final Map<Long, Professor> professores = new HashMap<>();

    /** Caminho do arquivo JSON para persistência dos professores. */
    private final String caminhoArquivo = "professores.json";

    /** Gson configurado para serialização e desserialização de professores, incluindo LocalDate. */
    private final Gson gson;

    /**
     * Construtor privado que inicializa o Gson e carrega os professores do arquivo JSON.
     */
    private ProfessorRepository() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
                    @Override
                    public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                        return LocalDate.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE);
                    }
                })
                .registerTypeAdapter(LocalDate.class, new JsonSerializer<LocalDate>() {
                    @Override
                    public JsonElement serialize(LocalDate src, Type typeOfSrc, JsonSerializationContext context) {
                        return new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE));
                    }
                })
                .create();

        carregarDoArquivo(); // carrega do JSON ao inicializar
    }

    /**
     * Retorna a instância única do repositório.
     *
     * @return Instância singleton do {@link ProfessorRepository}
     */
    public static ProfessorRepository getInstance() {
        return instancia;
    }

    /**
     * Retorna o mapa de professores em memória.
     *
     * @return Mapa de professores, indexado pelo CPF
     */
    public Map<Long, Professor> getProfessores() {
        return professores;
    }

    /**
     * Salva todos os professores em memória no arquivo JSON.
     */
    public void salvarNoArquivo() {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            List<Professor> lista = new ArrayList<>(professores.values());
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carrega os professores do arquivo JSON para a memória.
     * Limpa o mapa atual antes de carregar os dados e garante que o endereço nunca seja null.
     */
    public void carregarDoArquivo() {
        try (FileReader reader = new FileReader(caminhoArquivo)) {
            Type tipoLista = new TypeToken<List<Professor>>() {}.getType();
            List<Professor> lista = gson.fromJson(reader, tipoLista);

            if (lista == null) {
                lista = new ArrayList<>();
            }

            professores.clear();
            for (Professor p : lista) {
                if (p.getEndereco() == null) {
                    p.setEndereco(new Endereco()); // garante que nunca seja null
                }
                professores.put(p.getCpf(), p);
            }
        } catch (IOException e) {
            // Se não encontrar o arquivo, inicia vazio
        } catch (JsonSyntaxException e) {
            System.err.println("Erro ao ler JSON, inicializando lista vazia: " + e.getMessage());
            professores.clear();
        }
    }
}
