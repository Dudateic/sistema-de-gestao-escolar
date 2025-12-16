package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Turma;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/**
 * Repositório para a entidade {@link Turma}.
 * <p>
 * Diferente dos repositórios de pessoas (Aluno, Professor), este repositório
 * foi desenhado para operações diretas de leitura e escrita, sem manter um
 * Mapa de estado interno persistente entre as chamadas (Stateless).
 * </p>
 */
public class TurmaRepository extends AbstractJsonRepository<Turma> {

    private static final TurmaRepository instance = new TurmaRepository();

    private TurmaRepository() {
        super("turmas.json", new TypeToken<List<Turma>>() {}.getType());
    }

    public static TurmaRepository getInstance() {
        return instance;
    }

    /**
     * Persiste a lista de turmas fornecida.
     * @param lista Lista completa de turmas a ser salva.
     */
    public void salvarNoArquivo(List<Turma> lista) {
        super.salvarListaNoArquivo(lista);
    }

    /**
     * Recupera a lista atual de turmas do arquivo.
     * @return Lista de turmas.
     */
    public List<Turma> carregarDoArquivo() {
        return super.carregarListaDoArquivo();
    }
}