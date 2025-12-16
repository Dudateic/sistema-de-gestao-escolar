package com.escola.raiodesol.repository;

import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.google.gson.reflect.TypeToken;
import java.util.*;

/**
 * Repositório especializado para a entidade {@link Professor}.
 * <p>
 * Além da persistência padrão, esta classe garante a integridade dos dados
 * assegurando que nenhum professor seja carregado com endereço nulo.
 * </p>
 */
public class ProfessorRepository extends AbstractJsonRepository<Professor> {

    private static final ProfessorRepository instance = new ProfessorRepository();
    private final Map<Long, Professor> professores = new HashMap<>();

    private ProfessorRepository() {
        super("professores.json", new TypeToken<List<Professor>>() {}.getType());
        carregarDoArquivo();
    }

    public static ProfessorRepository getInstance() {
        return instance;
    }

    public Map<Long, Professor> getProfessores() {
        return professores;
    }

    public void salvarNoArquivo() {
        super.salvarListaNoArquivo(new ArrayList<>(professores.values()));
    }

    /**
     * Carrega professores do arquivo e popula o cache em memória.
     * <p>
     * <b>Regra de Negócio:</b> Se um professor vier do JSON com o campo endereço nulo,
     * uma nova instância vazia de {@link Endereco} será atribuída para evitar
     * {@link NullPointerException} no restante do sistema.
     * </p>
     */
    public void carregarDoArquivo() {
        List<Professor> lista = super.carregarListaDoArquivo();
        professores.clear();
        for (Professor p : lista) {
            if (p.getEndereco() == null) {
                p.setEndereco(new Endereco());
            }
            professores.put(p.getCpf(), p);
        }
    }
}