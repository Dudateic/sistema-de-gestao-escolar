package com.escola.raiodesol.service;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.repository.ResponsavelRepository;

import java.time.LocalDate;
import java.util.*;

/**
 * Serviço responsável por gerenciar a lógica de negócio de {@link Responsavel}.
 * Atua como intermediário entre {@link ResponsavelRepository}, {@link AlunoService} e {@link TurmaService},
 * fornecendo métodos para criar, atualizar, deletar, buscar e vincular responsáveis com seus dependentes,
 * incluindo validações e persistência em JSON.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * ResponsavelService service = new ResponsavelService();
 * service.salvarResponsavel(
 *      "Maria Souza", 12345678901L, 99887766L, LocalDate.of(1975, 5, 10),
 *      "Rua A", "Bairro B", 12345678L, "Cidade C", "Estado D");
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class ResponsavelService extends BaseService<Responsavel, Long> {

    /** Serviço de turmas utilizado para gerenciar alunos nas turmas. */
    private final TurmaService turmaService = new TurmaService();

    /** Serviço de alunos utilizado para gerenciar dependentes. */
    private final AlunoService alunoService = new AlunoService();

    /** Repositório singleton de responsáveis. */
    private final ResponsavelRepository repository = ResponsavelRepository.getInstance();

    /**
     * Cria e persiste um novo {@link Responsavel} com endereço e lista de dependentes vazia.
     *
     * @param nome Nome completo do responsável
     * @param cpf CPF do responsável
     * @param telefone Telefone do responsável
     * @param dataNascimento Data de nascimento
     * @param rua Rua do endereço
     * @param bairro Bairro do endereço
     * @param cep CEP do endereço
     * @param cidade Cidade do endereço
     * @param estado Estado do endereço
     */
    public void salvarResponsavel(String nome, Long cpf, long telefone, LocalDate dataNascimento,
                                  String rua, String bairro, long cep, String cidade, String estado) {
        Endereco endereco = new Endereco(rua, bairro, cep, cidade, estado);
        List<Aluno> dependentes = new ArrayList<>();
        Responsavel responsavel = new Responsavel(dependentes, telefone, nome, dataNascimento, endereco, cpf);
        criar(responsavel);
    }

    @Override
    public void criar(Responsavel responsavel) {
        Validador.validarResponsavel(responsavel);

        if (repository.getResponsavel().containsKey(responsavel.getCpf())) {
            atualizar(responsavel);
        }
        salvarOuAtualizar(responsavel);
    }

    @Override
    public void atualizar(Responsavel responsavel) {
        if (!repository.getResponsavel().containsKey(responsavel.getCpf())) {
            throw new NoSuchElementException("Responsável não encontrado com CPF: " + responsavel.getCpf());
        }
        salvarOuAtualizar(responsavel);
    }

    @Override
    public boolean deletar(Long cpf) {
        Validador.validar(Validador.cpfValido(cpf), "CPF inválido");
        boolean removido = repository.getResponsavel().remove(cpf) != null;
        if (removido) repository.salvarNoArquivo();
        return removido;
    }

    @Override
    public Responsavel buscarPorId(Long cpf) {
        Validador.validar(Validador.cpfValido(cpf), "CPF inválido");
        return repository.getResponsavel().get(cpf);
    }

    @Override
    public List<Responsavel> listarTodos() {
        return new ArrayList<>(repository.getResponsavel().values());
    }

    /**
     * Busca responsáveis cujo nome contenha o termo fornecido.
     *
     * @param termo Termo de pesquisa
     * @return Lista de responsáveis filtrada pelo nome
     */
    public List<Responsavel> buscarPorNome(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();

        List<Responsavel> resultados = new ArrayList<>();
        String filtro = termo.toLowerCase();

        for (Responsavel r : repository.getResponsavel().values()) {
            if (r.getNome() != null && r.getNome().toLowerCase().contains(filtro)) {
                resultados.add(r);
            }
        }
        return resultados;
    }

    /**
     * Deleta um responsável e todos os seus dependentes.
     * Também remove os alunos de suas turmas.
     *
     * @param responsavel Responsável a ser removido
     */
    public void deletarComDependentes(Responsavel responsavel) {
        if (responsavel.getDependentes() != null) {
            List<Aluno> dependentes = new ArrayList<>(responsavel.getDependentes());
            for (Aluno aluno : dependentes) {
                if (aluno.getTurmaAtual() != null) {
                    turmaService.removerAluno(aluno.getTurmaAtual(), aluno);
                }
                alunoService.deletar(aluno.getCpf());
            }
        }
        deletar(responsavel.getCpf());
    }

    /**
     * Retorna o total de responsáveis cadastrados.
     *
     * @return Número de responsáveis
     */
    public int contarResponsaveis() {
        return repository.getResponsavel().size();
    }

    /**
     * Vincula um {@link Aluno} como dependente de um {@link Responsavel}.
     *
     * @param responsavel Responsável a vincular
     * @param aluno Aluno dependente
     */
    public void vincularAluno(Responsavel responsavel, Aluno aluno) {
        responsavel.addDependente(aluno);
        repository.salvarNoArquivo();
    }

    /**
     * Salva ou atualiza um responsável no repositório e persiste no arquivo JSON.
     *
     * @param responsavel Responsável a salvar ou atualizar
     */
    private void salvarOuAtualizar(Responsavel responsavel) {
        repository.getResponsavel().put(responsavel.getCpf(), responsavel);
        repository.salvarNoArquivo();
    }
}
