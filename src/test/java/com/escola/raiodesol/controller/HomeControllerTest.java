package com.escola.raiodesol.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class HomeControllerTest {

    private HomeController homeController;
    private AlunoController alunoController;
    private TurmaController turmaController;
    private ProfessorController professorController;
    private ResponsavelController responsavelController;

    @BeforeEach
    void setup() {
        homeController = new HomeController();
        alunoController = new AlunoController();
        turmaController = new TurmaController();
        professorController = new ProfessorController();
        responsavelController = new ResponsavelController();
    }

    @Test
    void getTotalAlunosDeveRetornarZeroInicialmente() {
        int totalAlunos = homeController.getTotalAlunos();
        assertEquals(0, totalAlunos);
    }

    @Test
    void getTotalTurmasDeveRetornarZeroInicialmente() {
        int totalTurmas = homeController.getTotalTurmas();
        assertEquals(0, totalTurmas);
    }

    @Test
    void getTotalProfessoresDeveRetornarZeroInicialmente() {
        int totalProfessores = homeController.getTotalProfessores();
        assertEquals(0, totalProfessores);
    }

    @Test
    void getTotalResponsaveisDeveRetornarZeroInicialmente() {
        int totalResponsaveis = homeController.getTotalResponsaveis();
        assertEquals(0, totalResponsaveis);
    }

    @Test
    void getAtividadesRecentesDeveRetornarListaComItens() {
        var atividades = homeController.getAtividadesRecentes();
        assertNotNull(atividades);
        assertFalse(atividades.isEmpty());
        assertEquals("Sistema iniciado", atividades.get(0));
    }
}
