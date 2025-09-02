package com.escola.raiodesol.service;

import com.escola.raiodesol.model.*;
import com.escola.raiodesol.repository.AlunoRepository;

import java.time.LocalDate;
import java.util.*;

/**
 * Serviço responsável por gerenciar a lógica de negócio de {@link Aluno}.
 * Atua como intermediário entre o {@link AlunoRepository} e o controlador (Controller),
 * fornecendo métodos para criar, atualizar, deletar e consultar alunos, incluindo validações
 * e persistência em JSON.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * AlunoService service = new AlunoService();
 * Aluno aluno = service.criarAluno(
 *      "Maria Eduarda", LocalDate.of(2010, 5, 20), 12345678901L, "São Paulo",
 *      responsavel, "Rua X", "Bairro Y", 12345678L, "Cidade Z", "Estado W", turma);
 * </pre>
 *
 * @author Maria Eduarda
 * @version 1.0
 * @since 2025-09-01
 */
public class AlunoService extends BaseService<Aluno, Long> {

    /** Repositório singleton de alunos. */
    private final AlunoRepository repository = AlunoRepository.getInstance();

    /**
     * Cria um novo {@link Aluno}, vincula ao {@link Responsavel} e à {@link Turma},
     * valida os dados e persiste no JSON.
     *
     * @param nome Nome completo do aluno
     * @param dataNascimento Data de nascimento
     * @param cpf CPF do aluno
     * @param naturalidade Naturalidade
     * @param responsavel Responsável legal do aluno
     * @param rua Rua do endereço
     * @param bairro Bairro do endereço
     * @param cep CEP do endereço
     * @param cidade Cidade do endereço
     * @param estado Estado do endereço
     * @param turmaAtual Turma atual do aluno
     * @return Aluno criado
     */
    public Aluno criarAluno(String nome, LocalDate dataNascimento, Long cpf, String naturalidade,
                            Responsavel responsavel, String rua, String bairro, long cep,
                            String cidade, String estado, Turma turmaAtual) {
        Endereco endereco = new Endereco(rua, bairro, cep, cidade, estado);
        Aluno aluno = new Aluno(nome, dataNascimento, cpf, naturalidade, responsavel.getCpf(), endereco, turmaAtual);
        criar(aluno);

        if (responsavel != null) {
            responsavel.addDependente(aluno);
        }

        if (turmaAtual != null) {
            turmaAtual.getAlunos().add(aluno);
        }

        return aluno;
    }

    @Override
    public void criar(Aluno aluno) {
        Validador.validarAluno(aluno);

        if (repository.getAlunos().containsKey(aluno.getCpf())) {
            System.out.println("Aluno já cadastrado: " + aluno.getCpf());
            return;
        }

        repository.getAlunos().put(aluno.getCpf(), aluno);
        repository.salvarNoArquivo();
    }

    @Override
    public void atualizar(Aluno aluno) {
        Validador.validarAluno(aluno);

        if (!repository.getAlunos().containsKey(aluno.getCpf())) {
            throw new NoSuchElementException("Aluno não encontrado com CPF: " + aluno.getCpf());
        }

        repository.getAlunos().put(aluno.getCpf(), aluno);
        repository.salvarNoArquivo();
    }

    @Override
    public boolean deletar(Long id) {
        return false;
    }

    /**
     * Remove um aluno do repositório e desvincula do responsável.
     *
     * @param cpf CPF do aluno
     * @param responsavel Responsável do aluno
     * @return true se removido com sucesso
     */
    public boolean deletar(Long cpf , Responsavel responsavel) {
        Aluno aluno = repository.getAlunos().get(cpf);
        if (aluno != null) {
            if (responsavel != null) {
                responsavel.removerDependente(aluno);
            }
            repository.getAlunos().remove(cpf);
            repository.salvarNoArquivo();
            return true;
        }
        return deletar(cpf);
    }

    @Override
    public Aluno buscarPorId(Long cpf) {
        Validador.validar(Validador.cpfValido(cpf), "CPF inválido");
        return repository.getAlunos().get(cpf);
    }

    @Override
    public List<Aluno> listarTodos() {
        return new ArrayList<>(repository.getAlunos().values());
    }

    /**
     * Busca alunos cujo nome contenha o termo fornecido.
     *
     * @param termo Termo de pesquisa
     * @return Lista de alunos filtrada pelo nome
     */
    public List<Aluno> buscarPorNome(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();

        List<Aluno> resultados = new ArrayList<>();
        String filtro = termo.toLowerCase();

        for (Aluno aluno : repository.getAlunos().values()) {
            if (aluno.getNome() != null && aluno.getNome().toLowerCase().contains(filtro)) {
                resultados.add(aluno);
            }
        }

        return resultados;
    }

    /**
     * Retorna a quantidade total de alunos cadastrados.
     *
     * @return Número de alunos
     */
    public int contarAlunos() {
        return repository.getAlunos().size();
    }

    /**
     * Matricula um aluno em uma {@link Turma}.
     *
     * @param aluno Aluno a ser matriculado
     * @param turma Turma em que o aluno será matriculado
     */
    public void matricularEmTurma(Aluno aluno, Turma turma) {
        if (aluno == null || turma == null) return;
        aluno.setTurmaAtual(turma);
        repository.getAlunos().put(aluno.getCpf(), aluno);
        repository.salvarNoArquivo();
    }
}
