package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.HomeController;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class HomeJavaFX {

    @FXML private Label totalAlunosCard;
    @FXML private Label totalTurmasCard;
    @FXML private Label totalProfessoresCard;
    @FXML private Label totalResponsaveisCard;
    @FXML private ListView<String> recentActivities;

    private final HomeController homeController = new HomeController();

    private static final ObservableList<String> atividadesLog = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        recentActivities.setItems(atividadesLog);

        atualizarDashboard();
    }

    private void atualizarDashboard() {
        atualizarCards();
        carregarAtividadesDoBanco();
    }

    private void atualizarCards() {
        totalAlunosCard.setText(String.valueOf(homeController.getTotalAlunos()));
        totalTurmasCard.setText(String.valueOf(homeController.getTotalTurmas()));
        totalProfessoresCard.setText(String.valueOf(homeController.getTotalProfessores()));
        totalResponsaveisCard.setText(String.valueOf(homeController.getTotalResponsaveis()));
    }

    private void carregarAtividadesDoBanco() {
        if (atividadesLog.isEmpty()) {
            List<String> atividadesAntigas = homeController.getAtividadesRecentes();
            if (atividadesAntigas != null) {
                atividadesLog.addAll(atividadesAntigas);
            }
        }
    }

    /**
     * MÉTODO MÁGICO: Chame este método de qualquer outra classe (AlunoJavaFX, TurmaJavaFX)
     * para adicionar uma atividade na Home instantaneamente.
     * * @param mensagem A descrição da atividade (ex: "Novo Aluno Cadastrado: João")
     */
    public static void registrarLog(String mensagem) {
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        String logFormatado = "[" + hora + "] " + mensagem;

        Platform.runLater(() -> {
            atividadesLog.add(0, logFormatado); // Adiciona no topo da lista (índice 0)

            if (atividadesLog.size() > 50) {
                atividadesLog.remove(atividadesLog.size() - 1);
            }
        });
    }
}