package com.escola.raiodesol.service;

import com.escola.raiodesol.model.*;
import org.junit.jupiter.api.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProfessorServiceTest {

    private static ProfessorService professorService;
    private static AlunoService alunoService;
    private static Professor professor;
    private static Aluno aluno;
    private static Turma turma;

    @BeforeAll
    public static void setup() {
        professorService = new ProfessorService();
        alunoService = new AlunoService();
    }

    @Test
    @Order(1)
    public void criarProfessor() {
        // Cria professor manualmente
        professor = new Professor(
                null, 999888777L, "Maria Eduarda",
                LocalDate.of(1985, 5, 10), null,
                "Pedagogia", 12345678901L
        );

        // Salva no service usando método existente
        professorService.salvarProfessor(
                professor.getNome(),
                professor.getCpf(),
                professor.getTelefone(),
                professor.getDataNascimento(),
                professor.getEndereco().getRua(),
                professor.getEndereco().getBairro(),
                professor.getEndereco().getCep(),
                professor.getEndereco().getCidade(),
                professor.getEndereco().getEstado(),
                professor.getFormacao()
        );

        assertNotNull(professor);
        assertEquals("Maria Eduarda", professor.getNome());
    }

    @Test
    @Order(2)
    public void vincularTurmaRegente() {
        turma = new Turma("3º Ano", 2025, null);

        professorService.vincularTurma(professor, turma);

        assertEquals(turma, professor.getTurmaRegente());
    }

    @Test
    @Order(3)
    public void criarAlunoEVincularProfessor() {
        aluno = alunoService.criarAluno(
                "João Silva", LocalDate.of(2012, 3, 15),
                98765432100L, "Cidade C",
                professor, "Rua X", "Bairro Y", 54321000, "Cidade C", "Estado D", turma
        );

        professorService.vincularAluno(professor, aluno);

        assertTrue(professor.getDependentes().contains(aluno));
        assertEquals(turma, aluno.getTurmaAtual());
    }

    @Test
    @Order(4)
    public void contarProfessoresEDependentes() {
        assertTrue(professorService.contarProfessores() > 0);
        assertTrue(professorService.contarProfessorDependentes() > 0);
    }

    @Test
    @Order(5)
    public void deletarProfessorComDependentes() {
        professorService.deletarComDependentes(professor);

        assertEquals(0, professorService.contarProfessores());
    }
}
