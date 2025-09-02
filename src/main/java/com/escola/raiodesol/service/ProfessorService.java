package com.escola.raiodesol.service;

import com.escola.raiodesol.controller.TurmaController;
import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Professor;
import com.escola.raiodesol.model.Turma;
import com.escola.raiodesol.repository.ProfessorRepository;

import java.time.LocalDate;
import java.util.*;

/**
 * Serviço responsável por gerenciar a lógica de negócio de {@link Professor}.
 * Atua como intermediário entre o {@link ProfessorRepository}, {@link AlunoService} e {@link TurmaController},
 * fornecendo métodos para criar, atualizar, deletar, buscar e vincular professores com dependentes e turmas,
 * incluindo validações e persistência em JSON.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * ProfessorService service = new ProfessorService();
 * Professor prof = service.salvarProfessor(
 *      "João Silva", 12345678901L, 999888777L, LocalDate.of(1980, 4, 15),
 *      "Rua X", "Bairro Y", 12345678L, "Cidade Z", "Estado W",
 *      "Matemática");
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class ProfessorService extends BaseService<Professor, Long> {

    /** Serviço de alunos utilizado para gerenciar dependentes de professores. */
    private final AlunoService alunoService  =  new AlunoService();

    /** Controller de turmas utilizado para gerenciar a alocação de alunos. */
    private final TurmaController turmaController = new TurmaController();

    /** Repositório singleton de professores. */
    private final ProfessorRepository repository = ProfessorRepository.getInstance();

    /**
     * Cria e persiste um novo {@link Professor} com endereço e lista de dependentes vazia.
     *
     * @param nome Nome completo do professor
     * @param cpf CPF do professor
     * @param telefone Telefone do professor
     * @param dataNascimento Data de nascimento
     * @param rua Rua do endereço
     * @param bairro Bairro do endereço
     * @param cep CEP do endereço
     * @param cidade Cidade do endereço
     * @param estado Estado do endereço
     * @param formacao Formação acadêmica
     * @return Professor criado
     */
    public Professor salvarProfessor(String nome, Long cpf, long telefone, LocalDate dataNascimento,
                                     String rua, String bairro, long cep, String cidade, String estado,
                                     String formacao) {
        Endereco endereco = new Endereco(rua, bairro, cep, cidade, estado);
        List<Aluno> dependentes = new ArrayList<>();
        Professor professor = new Professor(dependentes, telefone, nome, dataNascimento, endereco, formacao, cpf);
        criar(professor);
        return professor;
    }

    @Override
    public void criar(Professor professor) {
        Validador.validarResponsavel(professor);

        if (repository.getProfessores().containsKey(professor.getCpf())) {
            throw new IllegalArgumentException("Professor já cadastrado: " + professor.getCpf());
        }
        salvarOuAtualizar(professor);
    }

    @Override
    public void atualizar(Professor professor) {
        if (!repository.getProfessores().containsKey(professor.getCpf())) {
            throw new NoSuchElementException("Professor não encontrado com CPF: " + professor.getCpf());
        }
        salvarOuAtualizar(professor);
    }

    @Override
    public boolean deletar(Long cpf) {
        boolean removido = repository.getProfessores().remove(cpf) != null;
        if (removido) repository.salvarNoArquivo();
        return removido;
    }

    @Override
    public Professor buscarPorId(Long cpf) {
        return repository.getProfessores().get(cpf);
    }

    @Override
    public List<Professor> listarTodos() {
        return new ArrayList<>(repository.getProfessores().values());
    }

    /**
     * Busca professores cujo nome contenha o termo fornecido.
     *
     * @param termo Termo de pesquisa
     * @return Lista de professores filtrada pelo nome
     */
    public List<Professor> buscarPorNome(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();
        List<Professor> resultados = new ArrayList<>();
        String filtro = termo.toLowerCase();

        for (Professor p : repository.getProfessores().values()) {
            if (p.getNome() != null && p.getNome().toLowerCase().contains(filtro)) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    /**
     * Vincula um {@link Aluno} como dependente de um {@link Professor}.
     *
     * @param professor Professor a vincular
     * @param aluno Aluno dependente
     */
    public void vincularAluno(Professor professor, Aluno aluno) {
        professor.addDependente(aluno);
        repository.salvarNoArquivo();
    }

    /**
     * Vincula uma {@link Turma} como turma regente de um {@link Professor}.
     *
     * @param professor Professor a vincular
     * @param turma Turma regente
     */
    public void vincularTurma(Professor professor, Turma turma) {
        professor.setTurmaRegente(turma);
        repository.salvarNoArquivo();
    }

    /**
     * Conta o número de professores que possuem dependentes.
     *
     * @return Quantidade de professores com dependentes
     */
    public int contarProfessorDependentes() {
        int count = 0;
        for (Professor p : repository.getProfessores().values()) {
            if (p.getDependentes() != null && !p.getDependentes().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Deleta um professor e todos os seus dependentes.
     * Também remove os alunos de suas turmas.
     *
     * @param professor Professor a ser removido
     */
    public void deletarComDependentes(Professor professor) {
        if (professor.getDependentes() != null) {
            for (Aluno aluno : new ArrayList<>(professor.getDependentes())) {
                if (aluno.getTurmaAtual() != null) {
                    turmaController.removerAlunoDaTurma(aluno.getTurmaAtual(), aluno);
                }
                alunoService.deletar(aluno.getCpf());
            }
        }
        deletar(professor.getCpf());
    }

    /**
     * Retorna o total de professores cadastrados.
     *
     * @return Número de professores
     */
    public int contarProfessores() {
        return repository.getProfessores().size();
    }

    /**
     * Salva ou atualiza um professor no repositório e persiste no arquivo JSON.
     *
     * @param professor Professor a salvar ou atualizar
     */
    private void salvarOuAtualizar(Professor professor) {
        repository.getProfessores().put(professor.getCpf(), professor);
        repository.salvarNoArquivo();
    }
}
