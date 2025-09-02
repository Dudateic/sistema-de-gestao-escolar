package com.escola.raiodesol.controllerfx;

import com.escola.raiodesol.controller.HomeController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class HomeJavaFX {

    @FXML private Label totalAlunosCard;
    @FXML private Label totalTurmasCard;
    @FXML private Label totalProfessoresCard;
    @FXML private Label totalResponsaveisCard;
    @FXML private ListView<String> recentActivities;

    private final HomeController homeController = new HomeController();

    @FXML
    public void initialize() {
        atualizarDashboard();
    }

    private void atualizarDashboard() {
        atualizarCards();
        carregarAtividadesRecentes();
    }

    private void atualizarCards() {
        totalAlunosCard.setText(String.valueOf(homeController.getTotalAlunos()));
        totalTurmasCard.setText(String.valueOf(homeController.getTotalTurmas()));
        totalProfessoresCard.setText(String.valueOf(homeController.getTotalProfessores()));
        totalResponsaveisCard.setText(String.valueOf(homeController.getTotalResponsaveis()));
    }

    private void carregarAtividadesRecentes() {
        recentActivities.getItems().setAll(homeController.getAtividadesRecentes());
    }
}