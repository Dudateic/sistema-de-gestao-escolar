package com.escola.raiodesol.service;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import com.escola.raiodesol.repository.TurmaRepository;

import java.util.*;

/**
 * Serviço responsável pela lógica de negócio relacionada a {@link Turma}.
 * Atua como intermediário entre {@link TurmaRepository} e a aplicação, fornecendo métodos para criar,
 * atualizar, deletar, listar e gerenciar turmas, incluindo vinculação de {@link Aluno} e {@link Professor}.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * TurmaService service = new TurmaService();
 * Turma turma = new Turma("5º Ano", 2025, professor);
 * service.criar(turma);
 * service.addAluno(turma, aluno);
 * </pre>
 *
 * <p>Inclui validações para duplicidade de turmas, alunos e professores.</p>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class TurmaService {

    /** Mapa interno de turmas, chaveada por "série-anoLetivo". */
    private final Map<String, Turma> turmas = new HashMap<>();

    /** Repositório singleton de turmas com persistência JSON. */
    private final TurmaRepository repository = TurmaRepository.getInstance();

    /**
     * Inicializa o serviço carregando todas as turmas do repositório.
     */
    public TurmaService() {
        List<Turma> lista = repository.carregarDoArquivo();
        for (Turma t : lista) {
            turmas.put(gerarChave(t), t);
        }
    }

    /**
     * Cria e persiste uma nova {@link Turma}.
     *
     * @param turma Turma a ser criada
     * @throws IllegalArgumentException se a turma já existir
     */
    public void criar(Turma turma) {
        String chave = gerarChave(turma);
        if (turmas.containsKey(chave)) {
            throw new IllegalArgumentException("Turma já existe: " + chave);
        }
        turmas.put(chave, turma);
        salvarOuAtualizar();
    }

    /**
     * Salva ou atualiza uma turma com validação de campos obrigatórios e duplicidade.
     *
     * @param turma Turma a salvar
     * @param chaveAntiga Chave anterior da turma (se houver)
     * @return Mensagem de erro ou string vazia se sucesso
     */
    public String salvarTurma(Turma turma, String chaveAntiga) {
        if (turma == null) return "Turma nula.";
        if (turma.getSerie() == null || turma.getSerie().isEmpty()) return "Série obrigatória.";
        if (turma.getAnoLetivo() <= 0) return "Ano letivo inválido.";
        if (turma.getProfessorRegente() == null) return "Professor obrigatório.";
        if (!validarTurma(turma, chaveAntiga)) return "Erro: Turma duplicada, professor ou aluno já cadastrado em outra turma.";

        String chave = gerarChave(turma);
        if (chaveAntiga != null && !chaveAntiga.isEmpty() && !chaveAntiga.equals(chave)) {
            turmas.remove(chaveAntiga);
        }
        turmas.put(chave, turma);
        salvarOuAtualizar();
        return "";
    }

    /**
     * Atualiza uma turma existente.
     *
     * @param turma Turma a atualizar
     * @throws NoSuchElementException se a turma não existir
     */
    public void atualizar(Turma turma) {
        String chave = gerarChave(turma);
        if (!turmas.containsKey(chave)) {
            throw new NoSuchElementException("Turma não encontrada: " + chave);
        }
        turmas.remove(chave);
        turmas.put(chave, turma);
        salvarOuAtualizar();
    }

    /**
     * Deleta uma turma do sistema.
     *
     * @param turma Turma a ser deletada
     * @return true se a turma foi removida, false caso contrário
     */
    public boolean deletar(Turma turma) {
        String chave = gerarChave(turma);
        Turma removida = turmas.remove(chave);
        if (removida != null) {
            salvarOuAtualizar();
            return true;
        }
        return false;
    }

    /**
     * Busca uma turma pelo ID (série).
     *
     * @param serie Série da turma
     * @return Turma correspondente ou null
     */
    public Turma buscarPorId(String serie) {
        return turmas.get(serie);
    }

    /**
     * Lista todas as turmas cadastradas.
     *
     * @return Lista de turmas
     */
    public List<Turma> listarTodos() {
        return new ArrayList<>(turmas.values());
    }

    /**
     * Adiciona um aluno a uma turma.
     * Remove o aluno de sua turma anterior, se existir.
     *
     * @param turma Turma de destino
     * @param aluno Aluno a adicionar
     */
    public void addAluno(Turma turma, Aluno aluno) {
        if (aluno.getTurmaAtual() != null) {
            removerAluno(aluno.getTurmaAtual(), aluno);
        }
        if (!turma.getAlunos().contains(aluno)) {
            turma.getAlunos().add(aluno);
            aluno.setTurmaAtual(turma);
        }
        salvarOuAtualizar();
    }

    /**
     * Remove um aluno de uma turma.
     *
     * @param turma Turma de origem
     * @param aluno Aluno a remover
     */
    public void removerAluno(Turma turma, Aluno aluno) {
        if (turma == null || aluno == null) return;
        turma.getAlunos().remove(aluno);
        aluno.setTurmaAtual(null);
        salvarOuAtualizar();
    }

    /**
     * Retorna o total de turmas cadastradas.
     *
     * @return Número de turmas
     */
    public int contarTodasTurmas() {
        return turmas.size();
    }

    /**
     * Verifica se uma turma é válida, sem duplicidade de professor ou aluno.
     *
     * @param turma Turma a validar
     * @param chaveAntiga Chave antiga da turma
     * @return true se válida, false se houver conflito
     */
    public boolean validarTurma(Turma turma, String chaveAntiga) {
        String novaChave = gerarChave(turma);
        if (turmas.containsKey(novaChave) && !novaChave.equals(chaveAntiga)) return false;

        for (Turma t : turmas.values()) {
            if (t.getProfessorRegente() != null && t.getProfessorRegente().equals(turma.getProfessorRegente())
                    && !gerarChave(t).equals(chaveAntiga)) return false;
            for (Aluno a : turma.getAlunos()) {
                if (!gerarChave(t).equals(chaveAntiga) && t.getAlunos().contains(a)) return false;
            }
        }
        return true;
    }

    /**
     * Verifica se um aluno está em outra turma diferente da fornecida.
     *
     * @param aluno Aluno a verificar
     * @param turmaAtual Turma atual do aluno
     * @return true se estiver em outra turma
     */
    public boolean alunoEmOutraTurma(Aluno aluno, Turma turmaAtual) {
        return listarTodos().stream()
                .filter(t -> !t.equals(turmaAtual))
                .anyMatch(t -> t.getAlunos().contains(aluno));
    }

    /**
     * Verifica se um professor é regente em outra turma.
     *
     * @param professor Professor a verificar
     * @param turmaAtual Turma atual do professor
     * @return true se o professor já é regente em outra turma
     */
    public boolean existeProfessorEmOutraTurma(Professor professor, Turma turmaAtual) {
        return listarTodos().stream()
                .filter(t -> !t.equals(turmaAtual))
                .anyMatch(t -> t.getProfessorRegente() != null && t.getProfessorRegente().equals(professor));
    }

    /**
     * Gera a chave única de uma turma, combinando série e ano letivo.
     *
     * @param t Turma
     * @return Chave no formato "serie-anoLetivo"
     */
    private String gerarChave(Turma t) {
        return t.getSerie() + "-" + t.getAnoLetivo();
    }

    /**
     * Persiste todas as turmas no repositório.
     */
    private void salvarOuAtualizar() {
        repository.salvarNoArquivo(new ArrayList<>(turmas.values()));
    }
}


