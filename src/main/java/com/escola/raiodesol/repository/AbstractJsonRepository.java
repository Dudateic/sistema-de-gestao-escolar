package com.escola.raiodesol.repository;

import com.google.gson.*;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe base abstrata para repositórios que persistem dados em formato JSON.
 * <p>
 * Esta classe centraliza a responsabilidade de configuração da biblioteca GSON,
 * conversão de tipos (incluindo {@link LocalDate}) e operações de entrada/saída (I/O) de arquivos.
 * Implementa uma variação do padrão <b>Template Method</b>, onde a lógica de infraestrutura
 * fica aqui e a lógica de negócio fica nas classes filhas.
 * </p>
 *
 * @param <T> O tipo de entidade que será armazenada (ex: {@code Aluno}, {@code Professor}).
 */
public abstract class AbstractJsonRepository<T> {

    /** Caminho relativo ou absoluto do arquivo JSON. */
    protected final String caminhoArquivo;

    /** Instância do Gson configurada com Pretty Printing e adaptadores de data. */
    protected final Gson gson;

    /**
     * Tipo da lista genérica ({@code List<T>}) necessário para o Gson fazer a
     * desserialização correta em tempo de execução.
     */
    protected final Type tipoLista;

    /**
     * Construtor protegido. Inicializa o GSON e garante a existência do arquivo.
     *
     * @param caminhoArquivo Nome ou caminho do arquivo JSON (ex: "alunos.json").
     * @param tipoLista O {@link Type} correspondente a {@code List<T>}. Geralmente obtido via {@code TypeToken}.
     */
    protected AbstractJsonRepository(String caminhoArquivo, Type tipoLista) {
        this.caminhoArquivo = caminhoArquivo;
        this.tipoLista = tipoLista;
        this.gson = criarGson();
        garantirArquivo();
    }

    /**
     * Cria e configura a instância do Gson.
     * Define o formato de data para ISO (yyyy-MM-dd) e ativa a formatação amigável (Pretty Printing).
     *
     * @return Uma instância configurada de {@link Gson}.
     */
    private Gson criarGson() {
        return new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, type, ctx) ->
                        LocalDate.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE))
                .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, type, ctx) ->
                        new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE)))
                .create();
    }

    /**
     * Lê o conteúdo do arquivo JSON e converte para uma lista de objetos do tipo {@code T}.
     *
     * @return Uma {@link List} contendo os objetos recuperados. Retorna uma lista vazia
     * caso ocorra erro de leitura ou o arquivo esteja vazio.
     */
    protected List<T> carregarListaDoArquivo() {
        try (FileReader reader = new FileReader(caminhoArquivo)) {
            List<T> lista = gson.fromJson(reader, tipoLista);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException | JsonSyntaxException e) {
            System.err.println("Erro ao carregar " + caminhoArquivo + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Serializa a lista fornecida e a escreve no arquivo JSON definido.
     * Sobrescreve o conteúdo anterior do arquivo.
     *
     * @param lista A lista de objetos {@code T} a ser persistida.
     */
    protected void salvarListaNoArquivo(List<T> lista) {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            gson.toJson(lista, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Verifica se o arquivo JSON existe no disco.
     * Caso não exista, cria um arquivo novo contendo um array JSON vazio {@code []}.
     */
    private void garantirArquivo() {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            salvarListaNoArquivo(new ArrayList<>());
        }
    }
}